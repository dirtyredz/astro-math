package com.dirtyredz.astromath.storage

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import com.dirtyredz.astromath.cockpit.Phase
import com.dirtyredz.astromath.players.*
import com.dirtyredz.astromath.session.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.annotation.SQLiteMode

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@SQLiteMode(SQLiteMode.Mode.NATIVE)
class GameDatabaseTest {
    private val context get() = RuntimeEnvironment.getApplication()
    private val prefs get() = context.getSharedPreferences("cadet", Context.MODE_PRIVATE)

    @Before fun reset() {
        context.deleteDatabase("patrol.db")
        prefs.edit().clear().commit()
    }

    private fun legacyPreferences() {
        prefs.edit().putInt("grade", 5).putInt("style", 2).putInt("hair", 3)
            .putInt("skin", 0).putBoolean("emoji", true).putInt("eyes", 2)
            .putBoolean("muted", true).putBoolean("reduced", true).commit()
    }

    private fun legacyDatabase(block: SQLiteDatabase.() -> Unit) {
        context.openOrCreateDatabase("patrol.db", Context.MODE_PRIVATE, null).use {
            it.execSQL("CREATE TABLE best(grade INTEGER PRIMARY KEY, points INTEGER NOT NULL)")
            it.execSQL("INSERT INTO best VALUES (0,0),(1,72),(2,48),(3,30),(4,50),(5,60)")
            it.version = 1
            it.block()
        }
    }

    private fun SQLiteDatabase.countRows(table: String) =
        rawQuery("SELECT count(*) FROM $table", null).use { it.moveToFirst(); it.getInt(0) }

    @Test fun preferencesAloneSeedGuestExactlyOnce() {
        legacyPreferences()
        val edited = GameDatabase(context).use { db ->
            val guest = db.load()!!.pilots.single()
            assertEquals(Cadet(5, 2, 3, 0, 5), guest.cadet)
            assertEquals(DeviceSettings(true, true), db.settings())
            db.save(guest.copy(cadet = Cadet()))!!.active
        }
        GameDatabase(context).use { db ->
            assertEquals(edited, db.load()!!.active)
            assertEquals(DeviceSettings(true, true), db.settings())
        }
    }

    @Test fun upgradePreservesAllRawTotalsAndDoesNotFabricateRuns() {
        legacyPreferences()
        legacyDatabase {}
        GameDatabase(context).use { db ->
            val guest = db.load()!!.active
            assertEquals(Cadet(5, 2, 3, 0, 5), guest.cadet)
            assertEquals(2, db.readableDatabase.version)
            listOf(0, 72, 48, 30, 50, 60).forEachIndexed { grade, points ->
                val session = db.save(guest.copy(cadet = guest.cadet.copy(grade = grade)))!!
                assertEquals(mapOf(guest.id to points), session.records)
                assertEquals(minOf(60, points / 10 * 10), session.best(guest))
            }
            assertEquals(0, db.readableDatabase.countRows("receipt"))
            val pilot = guest.copy(cadet = guest.cadet.copy(grade = 1))
            assertEquals(72, db.complete(RunCommit(PatrolLaunch(pilot), 60))!!.best)
            assertEquals(72, db.save(pilot)!!.records[pilot.id])
        }
    }

    @Test fun migrationFailureRollsBackSchemaAndVersionForRetry() {
        legacyDatabase { execSQL("CREATE TABLE receipt(conflict INTEGER)") }
        GameDatabase(context).use { assertNull(it.load()) }
        context.openOrCreateDatabase("patrol.db", Context.MODE_PRIVATE, null).use {
            assertEquals(1, it.version)
            assertEquals(6, it.countRows("best"))
            it.execSQL("DROP TABLE receipt")
        }
        GameDatabase(context).use { assertEquals(72, it.load()!!.records.values.single()) }
    }

    @Test fun sameNamesAndPicturesRemainIndependentAcrossRestartAndRename() {
        val first = Player("Maya", Picture.SUN)
        val second = Player("Maya", Picture.SUN, Cadet(style = 2))
        GameDatabase(context).use { db ->
            val guest = db.load()!!.pilots.single()
            assertEquals("Guest", guest.nickname)
            assertEquals(Cadet(), guest.cadet)
            db.configure(DeviceSettings(true, true))
            db.save(first)
            val pending = RunCommit(PatrolLaunch(first), 50)
            db.save(second)
            db.complete(RunCommit(PatrolLaunch(second), 30))
            db.complete(pending)
            assertEquals(second, db.load()!!.active)
            assertEquals(mapOf(first.id to 50, second.id to 30), db.load()!!.records)
            assertEquals("Maya #1", db.load()!!.displayName(first))
            assertEquals(first, db.select(first.id)!!.active)
            assertEquals("Maya #2", db.load()!!.displayName(second))
            db.save(first.copy(nickname = "Rio", picture = Picture.ORBIT, cadet = Cadet(grade = 4)))
        }
        GameDatabase(context).use { db ->
            val session = db.load()!!
            assertEquals(3, session.pilots.size)
            assertEquals(first.id, session.active.id)
            assertEquals("Rio · Orbit", session.active.identity)
            assertTrue(session.records.isEmpty())
            assertEquals(second, db.select(second.id)!!.active)
            assertEquals(DeviceSettings(true, true), db.settings())
            assertEquals(mapOf(first.id to 50, second.id to 30), db.load()!!.records)
        }
    }

    @Test fun flyShortcutCommitsGeneratedPatrolForChosenPilotOnly() {
        legacyPreferences()
        legacyDatabase {}
        GameDatabase(context).use { db ->
            var clock = 0L
            val vm = GameViewModel(db, { clock }, Dispatchers.Unconfined, CoroutineScope(Dispatchers.Unconfined))
            vm.visibility(true)
            val guest = vm.player
            val other = Player(guest.nickname, Picture.MOON, Cadet(grade = 5))
            vm.navigate(Screen.PILOTS)
            vm.navigate(Screen.ADD)
            vm.savePilot(other)
            assertNull(vm.best)
            vm.navigate(Screen.PILOTS)
            vm.select(guest, false)
            assertEquals(60, vm.best)
            vm.navigate(Screen.PILOTS)
            vm.select(other, true)
            assertEquals(Screen.FLIGHT, vm.screen)
            repeat(6) { index ->
                val question = vm.flight.run.current
                if (index == 0) {
                    val wrong = question.choices.indexOfFirst { it != question.answer }
                    vm.update { down(1, wrong); up(1) }
                    repeat(9) {
                        vm.missDrawn()
                        clock += 100
                        vm.update()
                    }
                    vm.update { proceed() }
                }
                vm.update { down(2, question.choices.indexOf(question.answer)); up(2) }
                clock += vm.phase.duration
                vm.update()
                if (vm.phase == Phase.JUMP) {
                    clock += Phase.JUMP.duration
                    vm.update()
                }
            }
            assertEquals(Screen.RESULTS, vm.screen)
            assertEquals(other, vm.result.receipt.launch.player)
            assertEquals(50, vm.best)
            assertEquals(60, vm.session.best(guest))
            vm.start()
            vm.pause()
            vm.hub()
            assertEquals(1, db.readableDatabase.countRows("receipt"))
        }
        GameDatabase(context).use { db ->
            val restored = db.load()!!
            assertEquals(Picture.MOON, restored.active.picture)
            assertEquals(50, restored.best(restored.active))
            assertEquals(60, restored.best(restored.pilots.single { it.picture == Picture.SHIP }))
        }
    }

    @Test fun bestFailureRollsBackReceiptAndRetryIsIdempotent() {
        GameDatabase(context).use { db ->
            val guest = db.load()!!.active
            val run = RunCommit(PatrolLaunch(guest), 40)
            val sql = db.writableDatabase
            sql.execSQL("""CREATE TRIGGER fail BEFORE INSERT ON best
                BEGIN SELECT RAISE(ABORT, 'full'); END""")
            assertNull(db.complete(run))
            assertEquals(0, sql.countRows("receipt"))
            assertTrue(db.load()!!.records.isEmpty())
            sql.execSQL("DROP TRIGGER fail")
            val result = db.complete(run)!!
            assertTrue(result.improved)
            assertEquals(result, db.complete(run))
            assertNull(db.complete(run.copy(score = 60)))
            assertEquals(1, sql.countRows("receipt"))
            assertFalse(db.complete(RunCommit(PatrolLaunch(guest), 20))!!.improved)
            assertEquals(2, sql.countRows("receipt"))
            assertEquals(40, db.load()!!.best(guest))
            db.complete(RunCommit(PatrolLaunch(guest), 60))
            assertEquals(result, db.complete(run))
            assertEquals(60, db.load()!!.best(guest))
        }
    }
}

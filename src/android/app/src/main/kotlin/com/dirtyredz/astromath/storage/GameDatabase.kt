package com.dirtyredz.astromath.storage

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.dirtyredz.astromath.players.Cadet

interface GuestStore : AutoCloseable {
    fun cadet(): Cadet
    fun save(c: Cadet)
    fun records(): Map<Int, Int>
    fun complete(grade: Int, score: Int): Int
}

internal fun readCadet(saved: Map<String, *>) = Cadet(
    grade = saved["grade"] as? Int ?: 1,
    style = saved["style"] as? Int ?: 0,
    hair = saved["hair"] as? Int ?: 0,
    skin = saved["skin"] as? Int ?: 1,
    hearts = saved["emoji"] == true,
    muted = saved["muted"] == true,
    reduced = saved["reduced"] == true,
)

class GameDatabase(context: Context) : SQLiteOpenHelper(context, "patrol.db", null, 1), GuestStore {
    private val prefs = context.getSharedPreferences("cadet", Context.MODE_PRIVATE)

    override fun cadet() = readCadet(prefs.all)

    override fun save(c: Cadet) {
        prefs.edit().putInt("grade", c.grade).putInt("style", c.style)
            .putInt("hair", c.hair).putInt("skin", c.skin)
            .putBoolean("emoji", c.hearts).putBoolean("muted", c.muted)
            .putBoolean("reduced", c.reduced).apply()
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE best(grade INTEGER PRIMARY KEY, points INTEGER NOT NULL)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        error("Missing migration from $oldVersion to $newVersion")
    }

    override fun records(): Map<Int, Int> = readableDatabase.rawQuery("SELECT grade, points FROM best", null).use {
        buildMap {
            while (it.moveToNext()) put(it.getInt(0), it.getInt(1))
        }
    }

    override fun complete(grade: Int, score: Int): Int = with(writableDatabase) {
        beginTransaction()
        try {
            execSQL("INSERT OR IGNORE INTO best VALUES(?, ?)", arrayOf<Any>(grade, score))
            execSQL("UPDATE best SET points = max(points, ?) WHERE grade = ?", arrayOf<Any>(score, grade))
            val best = rawQuery("SELECT points FROM best WHERE grade = ?", arrayOf(grade.toString())).use {
                check(it.moveToFirst())
                it.getInt(0)
            }
            setTransactionSuccessful()
            best
        } finally {
            endTransaction()
        }
    }
}

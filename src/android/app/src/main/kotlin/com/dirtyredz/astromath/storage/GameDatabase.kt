package com.dirtyredz.astromath.storage

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.dirtyredz.astromath.players.Cadet

class GameDatabase(context: Context) : SQLiteOpenHelper(context, "patrol.db", null, 1) {
    private val prefs = context.getSharedPreferences("cadet", Context.MODE_PRIVATE)

    fun cadet() = with(prefs) {
        Cadet(getInt("grade", 1), getInt("style", 0), getInt("hair", 0),
            getInt("eyes", 0), getInt("skin", 1), getBoolean("emoji", false),
            getBoolean("muted", false), getBoolean("reduced", false))
    }

    fun save(c: Cadet) {
        prefs.edit().putInt("grade", c.grade).putInt("style", c.style)
            .putInt("hair", c.hair).putInt("eyes", c.eyes).putInt("skin", c.skin)
            .putBoolean("emoji", c.emoji).putBoolean("muted", c.muted)
            .putBoolean("reduced", c.reduced).apply()
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE best(grade INTEGER PRIMARY KEY, points INTEGER NOT NULL)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        error("Missing migration from $oldVersion to $newVersion")
    }

    fun complete(grade: Int, score: Int): Int = with(writableDatabase) {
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

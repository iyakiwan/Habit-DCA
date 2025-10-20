package com.dicoding.habitapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.dicoding.habitapp.R
import com.dicoding.habitapp.utils.DB_NAME
import com.dicoding.habitapp.utils.KEY_HABITS
import com.dicoding.habitapp.utils.ONE
import com.dicoding.habitapp.utils.TitleColumnHabit.FOCUS_TIME
import com.dicoding.habitapp.utils.TitleColumnHabit.ID
import com.dicoding.habitapp.utils.TitleColumnHabit.PRIORITY_LEVEL
import com.dicoding.habitapp.utils.TitleColumnHabit.START_TIME
import com.dicoding.habitapp.utils.TitleColumnHabit.TITLE
import com.dicoding.habitapp.utils.ZERO
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.util.concurrent.Executors

//TODO 3 : Define room database class and prepopulate database using JSON
@Database(entities = [Habit::class], version = ONE, exportSchema = false)
abstract class HabitDatabase : RoomDatabase() {

    abstract fun habitDao(): HabitDao

    companion object {

        @Volatile
        private var INSTANCE: HabitDatabase? = null

        fun getInstance(context: Context): HabitDatabase = INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext, HabitDatabase::class.java, DB_NAME
            ).addCallback(object : Callback() {
                override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)
                    INSTANCE?.let { database ->
                        Executors.newSingleThreadScheduledExecutor().execute {
                            fillWithStartingData(context.applicationContext, database.habitDao())
                        }
                    }
                }
            }).build()
            INSTANCE = instance
            instance
        }

        private fun fillWithStartingData(context: Context, dao: HabitDao) {
            val jsonArray = loadJsonArray(context)
            try {
                if (jsonArray != null) {
                    for (i in ZERO until jsonArray.length()) {
                        val item = jsonArray.getJSONObject(i)
                        dao.insertAll(
                            Habit(
                                item.getInt(ID),
                                item.getString(TITLE),
                                item.getLong(FOCUS_TIME),
                                item.getString(START_TIME),
                                item.getString(PRIORITY_LEVEL)
                            )
                        )
                    }
                }
            } catch (exception: JSONException) {
                exception.printStackTrace()
            }
        }

        private fun loadJsonArray(context: Context): JSONArray? {
            val builder = StringBuilder()
            val `in` = context.resources.openRawResource(R.raw.habit)
            val reader = BufferedReader(InputStreamReader(`in`))
            var line: String?
            try {
                while (reader.readLine().also { line = it } != null) {
                    builder.append(line)
                }
                val json = JSONObject(builder.toString())
                return json.getJSONArray(KEY_HABITS)
            } catch (exception: IOException) {
                exception.printStackTrace()
            } catch (exception: JSONException) {
                exception.printStackTrace()
            }
            return null
        }

    }
}

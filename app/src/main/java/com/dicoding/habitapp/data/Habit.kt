package com.dicoding.habitapp.data

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.dicoding.habitapp.data.HabitName.COL_ID
import com.dicoding.habitapp.data.HabitName.COL_MINUTES_FOCUS
import com.dicoding.habitapp.data.HabitName.COL_PRIORITY_LEVEL
import com.dicoding.habitapp.data.HabitName.COL_START_TIME
import com.dicoding.habitapp.data.HabitName.COL_TITLE
import com.dicoding.habitapp.data.HabitName.TABLE_NAME
import com.dicoding.habitapp.utils.ZERO
import kotlinx.parcelize.Parcelize

//TODO 1 : Define a local database table using the schema in app/schema/habits.json
@Parcelize
@Entity(tableName = TABLE_NAME)
data class Habit(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = COL_ID)
    val id: Int = ZERO,
    @ColumnInfo(name = COL_TITLE)
    val title: String,
    @ColumnInfo(name = COL_MINUTES_FOCUS)
    val minutesFocus: Long,
    @ColumnInfo(name = COL_START_TIME)
    val startTime: String,
    @ColumnInfo(name = COL_PRIORITY_LEVEL)
    val priorityLevel: String
): Parcelable

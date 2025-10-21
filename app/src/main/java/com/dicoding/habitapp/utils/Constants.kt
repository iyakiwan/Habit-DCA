package com.dicoding.habitapp.utils

const val HABIT = "HABIT"
const val HABIT_ID = "HABIT_ID"
const val HABIT_TITLE = "HABIT_TITLE"
const val NOTIFICATION_ID = 100
const val NOTIFICATION_CHANNEL_ID = "notify-channel"
const val NOTIF_UNIQUE_WORK: String = "NOTIF_UNIQUE_WORK"
const val ZERO = 0
const val ONE = 1
const val TWO = 2
const val ANDROID_13_API = 33

const val DB_NAME = "habit.db"
const val KEY_HABITS = "habits"
const val TAG_TIME_PICKER = "timePicker"
const val PATTERN_TIME = "HH:mm"

object TitleColumnHabit {
    const val ID = "id"
    const val TITLE = "title"
    const val FOCUS_TIME = "focusTime"
    const val START_TIME = "startTime"
    const val PRIORITY_LEVEL = "priorityLevel"
}

object PriorityLevel {
    const val HIGH = "High"
    const val MEDIUM = "Medium"
    const val LOW = "Low"
}

object PreferenceTheme {
    const val THEME_ON = "on"
    const val THEME_OFF = "off"
}

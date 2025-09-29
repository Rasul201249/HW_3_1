package com.example.myapplication  // проверь, чтобы совпадало с твоим пакетом

import android.content.Context
import android.content.SharedPreferences

object CounterPrefs {

    private const val PREF_NAME = "counter_prefs"
    private const val KEY_COUNTER = "counter_value"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveCounter(context: Context, value: Int) {
        getPrefs(context).edit().putInt(KEY_COUNTER, value).apply()
    }

    fun loadCounter(context: Context): Int {
        return getPrefs(context).getInt(KEY_COUNTER, 0)
    }

    fun clearCounter(context: Context) {
        getPrefs(context).edit().remove(KEY_COUNTER).apply()
    }
}

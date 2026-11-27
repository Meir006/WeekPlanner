package com.example.weekplanner.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {
    private val darkKey = booleanPreferencesKey("dark_theme")

    val isDark = context.dataStore.data.map { it[darkKey] ?: false }

    suspend fun setDark(value: Boolean) {
        context.dataStore.edit { it[darkKey] = value }
    }
}
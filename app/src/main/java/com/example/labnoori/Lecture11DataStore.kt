// CSC 402 - Lecture 11 & Self-Learn Module 2: Preferences DataStore
package com.example.labnoori

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "settings")

object Lecture11Preferences {
    val USER_NAME_KEY = stringPreferencesKey("user_name")
}

fun getUserNameFlow(context: Context): Flow<String> {
    return context.dataStore.data
        .map { preferences ->
            preferences[Lecture11Preferences.USER_NAME_KEY] ?: "Student"
        }
}

suspend fun saveUserName(context: Context, name: String) {
    context.dataStore.edit { preferences ->
        preferences[Lecture11Preferences.USER_NAME_KEY] = name
    }
}

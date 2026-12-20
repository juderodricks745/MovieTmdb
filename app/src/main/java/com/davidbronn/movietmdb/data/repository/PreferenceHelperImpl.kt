package com.davidbronn.movietmdb.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.davidbronn.movietmdb.domain.repository.PreferenceHelper
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * Created by Jude on 17/May/2020
 */
@Singleton
class PreferenceHelperImpl @Inject constructor(
    @ApplicationContext context: Context
) : PreferenceHelper {

    private val dataStore = context.settingsDataStore

    override fun getTheme(): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[IS_DARK_KEY] ?: false
    }

    override suspend fun setTheme(isDark: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_DARK_KEY] = isDark
        }
    }

    companion object {
        private val IS_DARK_KEY = booleanPreferencesKey("is_dark")
    }
}

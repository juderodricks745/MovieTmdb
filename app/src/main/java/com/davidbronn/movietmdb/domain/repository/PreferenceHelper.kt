package com.davidbronn.movietmdb.domain.repository

import kotlinx.coroutines.flow.Flow

/**
 * Created by Jude on 17/June/2020
 */
interface PreferenceHelper {
    fun getTheme(): Flow<Boolean>
    suspend fun setTheme(isDark: Boolean)
}

package com.davidbronn.movietmdb.domain.repository

import androidx.paging.PagingData
import com.davidbronn.movietmdb.domain.model.ItemModel
import com.davidbronn.movietmdb.domain.model.Resource
import kotlinx.coroutines.flow.Flow

/**
 * Created by Jude on 03/October/2020
 */
interface MoviesRepository {
    fun fetchMovies(initialKey: Int? = null, onPageLoaded: (Int) -> Unit = {}): Flow<PagingData<ItemModel>>
    suspend fun searchMovies(query: String): Resource<List<ItemModel>>
}

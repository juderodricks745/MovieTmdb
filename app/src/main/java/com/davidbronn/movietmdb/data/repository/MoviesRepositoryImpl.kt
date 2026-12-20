package com.davidbronn.movietmdb.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.davidbronn.movietmdb.data.model.ResultsItemResponse
import com.davidbronn.movietmdb.domain.api.MoviesApi
import com.davidbronn.movietmdb.domain.mapper.Mapper
import com.davidbronn.movietmdb.domain.model.ItemModel
import com.davidbronn.movietmdb.domain.model.Resource
import com.davidbronn.movietmdb.domain.pagingsource.MoviesPagingSource
import com.davidbronn.movietmdb.domain.repository.MoviesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Created by Jude on 14/June/2020
 */
class MoviesRepositoryImpl @Inject constructor(
    private val moviesApi: MoviesApi,
    private val movieMapper: Mapper<ResultsItemResponse, ItemModel>
) :
    MoviesRepository {

    override fun fetchMovies(initialKey: Int?, onPageLoaded: (Int) -> Unit): Flow<PagingData<ItemModel>> {
        return Pager(
            config = PagingConfig(pageSize = NETWORK_PAGE_SIZE, enablePlaceholders = false),
            initialKey = initialKey,
            pagingSourceFactory = { MoviesPagingSource(moviesApi, movieMapper, onPageLoaded) }
        ).flow
    }

    override suspend fun searchMovies(query: String): Resource<List<ItemModel>> {
        return try {
            val response = moviesApi.searchMovies(query)
            val items = response.results.map { movieMapper.map(it) }
            Resource.Success(items)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Failed to search movies")
        }
    }

    companion object {
        private const val NETWORK_PAGE_SIZE = 20
    }
}

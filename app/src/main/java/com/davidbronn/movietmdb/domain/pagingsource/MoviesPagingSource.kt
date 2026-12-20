package com.davidbronn.movietmdb.domain.pagingsource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.davidbronn.movietmdb.data.model.ResultsItemResponse
import com.davidbronn.movietmdb.domain.api.MoviesApi
import com.davidbronn.movietmdb.domain.mapper.Mapper
import com.davidbronn.movietmdb.domain.model.ItemModel
import io.ktor.client.plugins.*
import java.io.IOException

/**
 * Created by Jude on 07/September/2020
 */

class MoviesPagingSource(
    private val moviesApi: MoviesApi,
    private val movieMapper: Mapper<ResultsItemResponse, ItemModel>,
    private val onPageLoaded: (page: Int) -> Unit = {}
) : PagingSource<Int, ItemModel>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ItemModel> {
        val pageNumber = params.key ?: 1
        return try {
            val response = moviesApi.fetchPopularMoviesAsync(pageNumber)
            val results = response.results
            val movieResults = results.filter { it.posterPath != null }.map { movieMapper.map(it) }
            onPageLoaded(pageNumber)
            LoadResult.Page(
                data = movieResults,
                prevKey = null,
                nextKey = if (pageNumber >= response.totalPages) null else pageNumber + 1
            )
        } catch (exception: IOException) {
            LoadResult.Error(exception)
        } catch (exception: ClientRequestException) {
            LoadResult.Error(exception)
        } catch (exception: ServerResponseException) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ItemModel>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}
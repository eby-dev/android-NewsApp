package com.ahmadabuhasan.newsapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ahmadabuhasan.newsapp.core.result.toAppError
import com.ahmadabuhasan.newsapp.data.remote.api.NewsApiService
import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesList
import retrofit2.HttpException
import java.io.IOException

private const val STARTING_PAGE = 1

class ArticlesPagingSource(
    private val api: NewsApiService,
    private val sources: String,
    private val q: String
) : PagingSource<Int, ArticlesList>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ArticlesList> {
        val page = params.key ?: STARTING_PAGE
        return try {
            val response =
                api.getArticles(sources = sources, q = q, page = page, pageSize = params.loadSize)
            LoadResult.Page(
                data = response.articles,
                prevKey = if (page == STARTING_PAGE) null else page - 1,
                nextKey = if (page >= response.totalResults) null else page + 1
            )
        } catch (e: IOException) {
            LoadResult.Error(e.toAppError())
        } catch (e: HttpException) {
            LoadResult.Error(e.toAppError())
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ArticlesList>): Int? {
        val anchorPosition = state.anchorPosition ?: return null
        val anchorPage = state.closestPageToPosition(anchorPosition) ?: return null
        return anchorPage.prevKey?.plus(1) ?: anchorPage.nextKey?.minus(1)
    }

}
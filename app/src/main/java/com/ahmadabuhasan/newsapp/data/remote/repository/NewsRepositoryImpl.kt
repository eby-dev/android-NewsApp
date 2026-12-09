package com.ahmadabuhasan.newsapp.data.remote.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.ahmadabuhasan.newsapp.data.mapper.toDomain
import com.ahmadabuhasan.newsapp.data.paging.ArticlesPagingSource
import com.ahmadabuhasan.newsapp.data.paging.SourcesPagingSource
import com.ahmadabuhasan.newsapp.data.remote.api.NewsApiService
import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesList
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesListResponse
import com.ahmadabuhasan.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private const val PAGE_SIZE = 20

class NewsRepositoryImpl @Inject constructor(
    private val api: NewsApiService
) : NewsRepository {

    override fun getNewsByCategory(category: String): Flow<PagingData<SourcesListResponse>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, initialLoadSize = PAGE_SIZE, enablePlaceholders = false),
            pagingSourceFactory = { SourcesPagingSource(api, category) }
        ).flow.map { pagingData -> pagingData.map { it.toDomain() } }
    }

    override fun getArticles(
        source: String,
        q: String
    ): Flow<PagingData<ArticlesList>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, initialLoadSize = PAGE_SIZE, enablePlaceholders = false),
            pagingSourceFactory = { ArticlesPagingSource(api, source, q) }
        ).flow.map { pagingData -> pagingData.map { it.toDomain() } }
    }

}
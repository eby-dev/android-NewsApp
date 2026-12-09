package com.ahmadabuhasan.newsapp.domain.repository

import androidx.paging.PagingData
import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesList
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesListResponse
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getNewsByCategory(category: String): Flow<PagingData<SourcesListResponse>>

    fun getArticles(source: String, q: String = ""): Flow<PagingData<ArticlesList>>
}
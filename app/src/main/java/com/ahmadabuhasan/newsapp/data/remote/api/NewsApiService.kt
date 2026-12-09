package com.ahmadabuhasan.newsapp.data.remote.api

import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesDto
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesDto
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("sources")
    suspend fun getSources(
        @Query("category") category: String = "",
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int
    ): SourcesDto

    @GET("everything")
    suspend fun getArticles(
        @Query("sources") sources: String = "",
        @Query("q") q: String = "",
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int
    ): ArticlesDto
}
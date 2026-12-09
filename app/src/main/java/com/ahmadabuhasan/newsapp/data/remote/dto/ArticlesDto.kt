package com.ahmadabuhasan.newsapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ArticlesDto(
    @SerializedName("status") val status: String? = null,
    @SerializedName("totalResults") val totalResults: Int = 0,
    @SerializedName("articles") val articles: List<ArticlesList> = listOf()
)

data class ArticlesList(
    @SerializedName("source") val source: Source? = null,
    @SerializedName("author") val author: String? = null,
    @SerializedName("title") val title: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("url") val url: String? = null,
    @SerializedName("urlToImage") val urlToImage: String? = null,
    @SerializedName("publishedAt") val publishedAt: String? = null,
    @SerializedName("content") val content: String? = null
)

data class Source(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String? = null
)

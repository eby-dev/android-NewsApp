package com.ahmadabuhasan.newsapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SourcesDto(
    @SerializedName("status") val status: String? = null,
    @SerializedName("totalResults") val totalResults: Int = 0,
    @SerializedName("sources") val sources: List<SourcesListResponse> = listOf()
)

data class SourcesListResponse(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("url") val url: String? = null,
    @SerializedName("category") val category: String? = null,
    @SerializedName("language") val language: String? = null,
    @SerializedName("country") val country: String? = null
)
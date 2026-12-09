package com.ahmadabuhasan.newsapp.data.mapper

import com.ahmadabuhasan.newsapp.data.remote.dto.Source
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesDto
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesListResponse

fun SourcesDto.toDomain(): SourcesDto = SourcesDto(
    status = status,
    totalResults = totalResults,
    sources = sources
)

fun SourcesListResponse.toDomain(): SourcesListResponse =
    SourcesListResponse(
        id = id,
        name = name,
        description = description,
        url = url,
        category = category,
        language = language,
        country = country
    )

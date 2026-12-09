package com.ahmadabuhasan.newsapp.data.mapper

import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesDto
import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesList
import com.ahmadabuhasan.newsapp.data.remote.dto.Source

fun ArticlesDto.toDomain(): ArticlesDto = ArticlesDto(
    status = status,
    totalResults = totalResults,
    articles = articles
)

fun ArticlesList.toDomain(): ArticlesList = ArticlesList(
    source = source,
    author = author,
    title = title,
    description = description,
    url = url,
    urlToImage = urlToImage,
    publishedAt = publishedAt,
    content = content
)

fun Source.toDomain(): Source = Source(id = id, name = name)
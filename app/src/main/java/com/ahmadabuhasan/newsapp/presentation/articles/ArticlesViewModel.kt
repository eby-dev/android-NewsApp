package com.ahmadabuhasan.newsapp.presentation.articles

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesList
import com.ahmadabuhasan.newsapp.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class ArticlesViewModel @Inject constructor(
    repository: NewsRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val dataId: String = checkNotNull(savedStateHandle["id"]) {
        "ArticlesFragment requires a id argument"
    }

    val titleName: String = savedStateHandle["name"] ?: ""

    private val searchQuery = MutableStateFlow("")

    @OptIn(ExperimentalCoroutinesApi::class)
    val articles: Flow<PagingData<ArticlesList>> =
        searchQuery
            .flatMapLatest { query ->
                repository.getArticles(
                    source = dataId,
                    q = query
                )
            }
            .cachedIn(viewModelScope)

    fun searchArticles(query: String) {
        searchQuery.value = query
    }
}
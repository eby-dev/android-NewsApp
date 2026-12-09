package com.ahmadabuhasan.newsapp.presentation.sources

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.filter
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesListResponse
import com.ahmadabuhasan.newsapp.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

@HiltViewModel
class SourcesViewModel @Inject constructor(
    repository: NewsRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val categoryValue: String = checkNotNull(savedStateHandle["value"]) {
        "SourcesFragment requires a category argument"
    }

    val categoryTitle: String = savedStateHandle["title"] ?: ""

    val sources: Flow<PagingData<SourcesListResponse>> = repository.getNewsByCategory(categoryValue)
        .cachedIn(viewModelScope)

    private val searchQuery = MutableStateFlow("")

    val filteredSources = combine(sources, searchQuery) { pagingData, query ->
        pagingData.filter { source ->
            source.name?.contains(query, ignoreCase = true) == true ||
                    source.description.orEmpty().contains(query, ignoreCase = true)
        }
    }

    fun searchSources(query: String) {
        searchQuery.value = query
    }
}
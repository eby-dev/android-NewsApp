package com.ahmadabuhasan.newsapp.presentation.sources

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.paging.LoadState
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.ahmadabuhasan.newsapp.R
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesListResponse
import com.ahmadabuhasan.newsapp.databinding.FragmentSourcesBinding
import com.ahmadabuhasan.newsapp.presentation.NewsPagingLoadStateAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SourcesFragment : Fragment(R.layout.fragment_sources) {

    private var _binding: FragmentSourcesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SourcesViewModel by viewModels()
    private val sourceAdapter = SourcesAdapter(onClick = ::navigateToArticle)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSourcesBinding.bind(view)

        binding.toolbar.title = "News " + viewModel.categoryTitle
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        setupRecyclerView()
        binding.buttonRetry.setOnClickListener { sourceAdapter.retry() }

        fetchSources()
        searchSources()
    }

    private fun setupRecyclerView() {
        val footerAdapter = NewsPagingLoadStateAdapter { sourceAdapter.retry() }
        binding.rvSources.adapter = ConcatAdapter(sourceAdapter, footerAdapter)

        binding.rvSources.layoutManager = LinearLayoutManager(requireContext())

        val divider = DividerItemDecoration(
            requireContext(),
            LinearLayoutManager.VERTICAL
        )
        binding.rvSources.addItemDecoration(divider)
    }

    private fun fetchSources() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sources.collectLatest { pagingData ->
                    sourceAdapter.submitData(pagingData)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                sourceAdapter.loadStateFlow.collectLatest { loadStates ->
                    val refresh = loadStates.refresh
                    val isEmpty = refresh is LoadState.NotLoading && sourceAdapter.itemCount == 0

                    binding.progressBar.isVisible = refresh is LoadState.Loading
                    binding.layoutError.isVisible = refresh is LoadState.Error
                    binding.textEmpty.isVisible = isEmpty
                    binding.rvSources.isVisible = refresh is LoadState.NotLoading && !isEmpty

                    if (refresh is LoadState.Error) {
                        binding.textError.text = refresh.error.message ?: "Something went wrong."
                    }
                }
            }
        }
    }

    private fun searchSources() {
        binding.etSearchSource.doAfterTextChanged {
            viewModel.searchSources(it.toString())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.filteredSources.collectLatest { pagingData ->
                    sourceAdapter.submitData(pagingData)
                }
            }
        }
    }

    private fun navigateToArticle(data: SourcesListResponse) {
        findNavController().navigate(
            R.id.action_sourcesFragment_to_articlesFragment,
            bundleOf("id" to data.id, "name" to data.name)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.rvSources.adapter = null
        _binding = null
    }

}
package com.ahmadabuhasan.newsapp.presentation.articles

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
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
import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesList
import com.ahmadabuhasan.newsapp.databinding.FragmentArticlesBinding
import com.ahmadabuhasan.newsapp.databinding.FragmentCategoryBinding
import com.ahmadabuhasan.newsapp.presentation.sources.NewsPagingLoadStateAdapter
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ArticlesFragment : Fragment(R.layout.fragment_articles) {

    private var _binding: FragmentArticlesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ArticlesViewModel by viewModels()
    private val articleAdapter = ArticlesAdapter(onClick = ::navigateToWebview)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentArticlesBinding.bind(view)

        binding.toolbar.title = viewModel.titleName
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        setupRecyclerView()
        binding.buttonRetry.setOnClickListener { articleAdapter.retry() }

        fetchArticles()
        searchArticles()
    }

    private fun setupRecyclerView() {
        val footerAdapter = NewsPagingLoadStateAdapter { articleAdapter.retry() }
        binding.rvArticles.adapter = ConcatAdapter(articleAdapter, footerAdapter)

        binding.rvArticles.layoutManager = LinearLayoutManager(requireContext())

        val divider = DividerItemDecoration(
            requireContext(),
            LinearLayoutManager.VERTICAL
        )
        binding.rvArticles.addItemDecoration(divider)
    }

    private fun fetchArticles() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.articles.collectLatest { pagingData ->
                    articleAdapter.submitData(pagingData)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                articleAdapter.loadStateFlow.collectLatest { loadStates ->
                    val refresh = loadStates.refresh
                    val isEmpty = refresh is LoadState.NotLoading && articleAdapter.itemCount == 0

                    binding.progressBar.isVisible = refresh is LoadState.Loading
                    binding.layoutError.isVisible = refresh is LoadState.Error
                    binding.textEmpty.isVisible = isEmpty
                    binding.rvArticles.isVisible = refresh is LoadState.NotLoading && !isEmpty

                    if (refresh is LoadState.Error) {
                        binding.textError.text = refresh.error.message ?: "Something went wrong."
                    }
                }
            }
        }
    }

    private fun searchArticles() {
        binding.etSearchArticles.doAfterTextChanged {
            viewModel.searchArticles(it.toString())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.articles.collectLatest { pagingData ->
                    articleAdapter.submitData(pagingData)
                }
            }
        }
    }

    private fun navigateToWebview(data: ArticlesList) {
        findNavController().navigate(
            R.id.action_articlesFragment_to_webviewFragment,
            bundleOf("url" to data.url, "title" to data.title)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.rvArticles.adapter = null
        _binding = null
    }

}
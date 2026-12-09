package com.ahmadabuhasan.newsapp.presentation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.ahmadabuhasan.newsapp.R
import com.ahmadabuhasan.newsapp.databinding.FragmentWebviewBinding

class WebviewFragment : Fragment(R.layout.fragment_webview) {

    private var _binding: FragmentWebviewBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentWebviewBinding.bind(view)

        val url = requireArguments().getString("url").orEmpty()
        val title = requireArguments().getString("title").orEmpty()

        binding.toolbar.title = title
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        binding.webViewArticle.settings.javaScriptEnabled = false
        binding.webViewArticle.loadUrl(url)
    }

    override fun onDestroyView() {
        binding.webViewArticle.destroy()
        _binding = null
        super.onDestroyView()
    }

}
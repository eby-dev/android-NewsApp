package com.ahmadabuhasan.newsapp.presentation.category

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.SimpleAdapter
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.ahmadabuhasan.newsapp.R
import com.ahmadabuhasan.newsapp.databinding.FragmentCategoryBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CategoryFragment : Fragment(R.layout.fragment_category) {

    private var _binding: FragmentCategoryBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCategoryBinding.bind(view)

        setupCategory()
    }

    private fun setupCategory() {
        val titles = resources.getStringArray(R.array.list_titles)
        val values = resources.getStringArray(R.array.list_values)

        val dataList = titles.zip(values).map { (title, value) ->
            mapOf("title" to title, "value" to value)
        }

        val adapter = SimpleAdapter(
            context,
            dataList,
            android.R.layout.simple_list_item_1,
            arrayOf("title"),
            intArrayOf(android.R.id.text1)
        )

        binding.listviewCategory.adapter = adapter
        binding.listviewCategory.onItemClickListener =
            AdapterView.OnItemClickListener { _, _, position, _ ->
                val item = dataList[position]

                findNavController().navigate(
                    R.id.action_categoryFragment_to_sourcesFragment,
                    bundleOf("title" to item["title"], "value" to item["value"])
                )
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.listviewCategory.adapter = null
        _binding = null
    }

}
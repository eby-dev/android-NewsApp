package com.ahmadabuhasan.newsapp.presentation.sources

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.ahmadabuhasan.newsapp.data.remote.dto.SourcesListResponse
import com.ahmadabuhasan.newsapp.databinding.ItemSourceBinding

class SourcesAdapter(
    private val onClick: (SourcesListResponse) -> Unit
) : PagingDataAdapter<SourcesListResponse, SourcesAdapter.ViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SourcesAdapter.ViewHolder {
        val binding = ItemSourceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: SourcesAdapter.ViewHolder, position: Int) {
        getItem(position)?.let { holder.bind(it) }
    }

    class ViewHolder(
        private val binding: ItemSourceBinding,
        private val onClick: (SourcesListResponse) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(data: SourcesListResponse) {
            binding.tvSourceName.text = data.name
            binding.tvSourceDescription.text = data.description
            binding.tvSourceCategory.text = data.category

            binding.root.setOnClickListener { onClick(data) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<SourcesListResponse>() {
        override fun areItemsTheSame(oldItem: SourcesListResponse, newItem: SourcesListResponse) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: SourcesListResponse,
            newItem: SourcesListResponse
        ) = oldItem == newItem
    }

}
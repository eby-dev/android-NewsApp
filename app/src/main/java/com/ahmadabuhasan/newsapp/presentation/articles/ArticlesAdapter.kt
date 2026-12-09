package com.ahmadabuhasan.newsapp.presentation.articles

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.ahmadabuhasan.newsapp.R
import com.ahmadabuhasan.newsapp.data.remote.dto.ArticlesList
import com.ahmadabuhasan.newsapp.databinding.ItemArticleBinding
import com.bumptech.glide.Glide
import okhttp3.internal.concurrent.formatDuration
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.TimeZone

class ArticlesAdapter(
    private val onClick: (ArticlesList) -> Unit
) : PagingDataAdapter<ArticlesList, ArticlesAdapter.ViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ArticlesAdapter.ViewHolder {
        val binding = ItemArticleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: ArticlesAdapter.ViewHolder, position: Int) {
        getItem(position)?.let { holder.bind(it) }
    }

    class ViewHolder(
        private val binding: ItemArticleBinding,
        private val onClick: (ArticlesList) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(data: ArticlesList) {
            Glide.with(binding.ivArticleImage)
                .load(data.urlToImage)
                .placeholder(R.drawable.placeholder_image)
                .error(R.drawable.placeholder_image)
                .centerCrop()
                .into(binding.ivArticleImage)
            binding.tvArticleTitle.text = data.title
            binding.tvArticleDescription.text = data.description
            binding.tvArticleDate.text = data.publishedAt?.let {
                formatDate(it)
            } ?: "-"

            binding.root.setOnClickListener { onClick(data) }
        }

        private fun formatDate(date: String): String {
            val inputFormat = SimpleDateFormat(
                "yyyy-MM-dd'T'HH:mm:ss'Z'",
                Locale.US
            ).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }

            val outputFormat = SimpleDateFormat(
                "dd MMM yyyy, HH:mm",
                Locale("id", "ID")
            ).apply {
                timeZone = TimeZone.getDefault()
            }

            return inputFormat.parse(date)?.let {
                outputFormat.format(it)
            } ?: date
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<ArticlesList>() {
        override fun areItemsTheSame(oldItem: ArticlesList, newItem: ArticlesList) =
            oldItem.source?.id == newItem.source?.id

        override fun areContentsTheSame(
            oldItem: ArticlesList,
            newItem: ArticlesList
        ) = oldItem == newItem
    }

}
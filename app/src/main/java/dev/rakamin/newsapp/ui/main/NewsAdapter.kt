package dev.rakamin.newsapp.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import dev.rakamin.newsapp.R
import dev.rakamin.newsapp.databinding.ItemNewsBinding
import dev.rakamin.newsapp.domain.model.Article
import dev.rakamin.newsapp.ui.common.DateFormatter

class NewsAdapter(private val onClick: (Article) -> Unit) : ListAdapter<Article, NewsAdapter.Holder>(Diff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = Holder(
        ItemNewsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )
    override fun onBindViewHolder(holder: Holder, position: Int) = holder.bind(getItem(position))
    inner class Holder(private val binding: ItemNewsBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Article) = with(binding) {
            title.text = item.title
            description.text = item.description.ifBlank { root.context.getString(R.string.description_fallback) }
            meta.text = root.context.getString(R.string.news_meta, item.source, DateFormatter.format(item.publishedAt))
            Glide.with(image).load(item.imageUrl).placeholder(R.drawable.bg_image_placeholder).error(R.drawable.bg_image_placeholder).centerCrop().into(image)
            root.setOnClickListener { onClick(item) }
        }
    }
    object Diff : DiffUtil.ItemCallback<Article>() {
        override fun areItemsTheSame(a: Article, b: Article) = a.url == b.url
        override fun areContentsTheSame(a: Article, b: Article) = a == b
    }
}

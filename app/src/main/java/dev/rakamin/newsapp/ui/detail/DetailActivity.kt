package dev.rakamin.newsapp.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.android.material.snackbar.Snackbar
import dev.rakamin.newsapp.R
import dev.rakamin.newsapp.databinding.ActivityDetailBinding
import dev.rakamin.newsapp.domain.model.Article
import dev.rakamin.newsapp.ui.common.DateFormatter
import dev.rakamin.newsapp.utils.show

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        val url = intent.getStringExtra(EXTRA_URL).orEmpty()
        binding.title.text = title
        binding.source.text = intent.getStringExtra(EXTRA_SOURCE).orEmpty()
        binding.date.text = DateFormatter.format(intent.getStringExtra(EXTRA_DATE))
        val author = intent.getStringExtra(EXTRA_AUTHOR).orEmpty()
        binding.author.text = getString(R.string.written_by, author)
        binding.author.show(author.isNotBlank())
        binding.description.text = intent.getStringExtra(EXTRA_DESCRIPTION).orEmpty().ifBlank { getString(R.string.description_fallback) }
        binding.content.text = intent.getStringExtra(EXTRA_CONTENT).orEmpty().ifBlank { getString(R.string.content_fallback) }
        Glide.with(this).load(intent.getStringExtra(EXTRA_IMAGE)).placeholder(R.drawable.bg_image_placeholder).error(R.drawable.bg_image_placeholder).centerCrop().into(binding.image)
        binding.readMore.setOnClickListener {
            if (url.isBlank()) Snackbar.make(binding.root, R.string.link_unavailable, Snackbar.LENGTH_SHORT).show()
            else runCatching { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
                .onFailure { Snackbar.make(binding.root, R.string.browser_unavailable, Snackbar.LENGTH_SHORT).show() }
        }
    }

    companion object {
        private const val EXTRA_TITLE = "title"; private const val EXTRA_URL = "url"
        private const val EXTRA_SOURCE = "source"; private const val EXTRA_DATE = "date"
        private const val EXTRA_AUTHOR = "author"; private const val EXTRA_DESCRIPTION = "description"
        private const val EXTRA_CONTENT = "content"; private const val EXTRA_IMAGE = "image"
        fun createIntent(context: android.content.Context, item: Article) = Intent(context, DetailActivity::class.java).apply {
            putExtra(EXTRA_TITLE, item.title); putExtra(EXTRA_URL, item.url); putExtra(EXTRA_SOURCE, item.source)
            putExtra(EXTRA_DATE, item.publishedAt); putExtra(EXTRA_AUTHOR, item.author)
            putExtra(EXTRA_DESCRIPTION, item.description); putExtra(EXTRA_CONTENT, item.content); putExtra(EXTRA_IMAGE, item.imageUrl)
        }
    }
}

package dev.rakamin.newsapp.ui.main

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import dev.rakamin.newsapp.databinding.ActivityMainBinding
import dev.rakamin.newsapp.ui.detail.DetailActivity
import dev.rakamin.newsapp.utils.show
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private val headlineAdapter = HeadlineAdapter(::openDetail)
    private val newsAdapter = NewsAdapter(::openDetail)
    private var lastError: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.headlines.apply { layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false); adapter = headlineAdapter }
        binding.news.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = newsAdapter
            addOnScrollListener(PaginationScrollListener(viewModel::loadNextPage))
        }
        binding.swipeRefresh.setColorSchemeResources(dev.rakamin.newsapp.R.color.mandiri_yellow, dev.rakamin.newsapp.R.color.mandiri_navy)
        binding.swipeRefresh.setOnRefreshListener { viewModel.loadInitial(refresh = true) }
        binding.retry.setOnClickListener { viewModel.loadInitial() }
        lifecycleScope.launch { repeatOnLifecycle(Lifecycle.State.STARTED) { viewModel.state.collect(::render) } }
    }

    private fun render(state: NewsUiState) = with(binding) {
        headlineAdapter.submitList(state.headlines)
        newsAdapter.submitList(state.articles)
        swipeRefresh.isRefreshing = state.refreshing
        loading.show(state.initialLoading)
        nextPageLoading.show(state.loadingNextPage)
        headlines.show(state.headlines.isNotEmpty())
        headlineTitle.show(state.headlines.isNotEmpty())
        val fullError = state.error != null && state.articles.isEmpty() && !state.initialLoading
        errorGroup.show(fullError)
        errorMessage.text = state.error
        emptyGroup.show(!fullError && !state.initialLoading && state.articles.isEmpty())
        news.show(state.articles.isNotEmpty())
        if (state.error != null && !fullError && state.error != lastError) Snackbar.make(root, state.error, Snackbar.LENGTH_LONG).show()
        lastError = state.error
        state.notice?.let { Snackbar.make(root, it, Snackbar.LENGTH_SHORT).show(); viewModel.consumeNotice() }
    }

    private fun openDetail(article: dev.rakamin.newsapp.domain.model.Article) = startActivity(DetailActivity.createIntent(this, article))
}

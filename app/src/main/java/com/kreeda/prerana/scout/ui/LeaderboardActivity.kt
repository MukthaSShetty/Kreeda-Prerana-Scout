package com.kreeda.prerana.scout.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.databinding.ActivityLeaderboardBinding
import com.kreeda.prerana.scout.viewmodel.AthleteViewModel
import com.kreeda.prerana.scout.viewmodel.AthleteViewModelFactory
import kotlinx.coroutines.launch

class LeaderboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLeaderboardBinding
    private val adapter = LeaderboardAdapter()

    private val viewModel: AthleteViewModel by viewModels {
        AthleteViewModelFactory(application as App)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLeaderboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.recyclerLeaderboard.adapter = adapter

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.observeLeaderboard().collect { list ->
                    binding.textEmptyLeaderboard.isVisible = list.isEmpty()
                    adapter.submitList(list)
                }
            }
        }
    }
}


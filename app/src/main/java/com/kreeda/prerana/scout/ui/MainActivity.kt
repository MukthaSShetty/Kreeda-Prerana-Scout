package com.kreeda.prerana.scout.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.databinding.ActivityMainBinding
import com.kreeda.prerana.scout.viewmodel.AthleteViewModel
import com.kreeda.prerana.scout.viewmodel.AthleteViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val adapter = AthleteAdapter { athlete ->
        startActivity(
            Intent(this, AthleteDetailActivity::class.java)
                .putExtra(AthleteDetailActivity.EXTRA_ATHLETE_ID, athlete.id)
        )
    }

    private val viewModel: AthleteViewModel by viewModels {
        AthleteViewModelFactory(application as App)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerAthletes.adapter = adapter

        binding.buttonLeaderboard.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }

        binding.buttonBatchEntry.setOnClickListener {
            startActivity(Intent(this, BatchEntryActivity::class.java))
        }

        binding.buttonAddAthlete.setOnClickListener {
            startActivity(Intent(this, AddAthleteActivity::class.java))
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.athletes.collect { list ->
                    binding.textEmpty.isVisible = list.isEmpty()
                    adapter.submitList(list)
                }
            }
        }
    }
}

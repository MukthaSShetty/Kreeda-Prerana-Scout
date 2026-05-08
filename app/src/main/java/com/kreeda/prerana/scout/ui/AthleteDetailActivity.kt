package com.kreeda.prerana.scout.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.snackbar.Snackbar
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.R
import com.kreeda.prerana.scout.databinding.ActivityAthleteDetailBinding
import com.kreeda.prerana.scout.viewmodel.AthleteViewModel
import com.kreeda.prerana.scout.viewmodel.AthleteViewModelFactory
import kotlinx.coroutines.launch

class AthleteDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAthleteDetailBinding
    private val performanceAdapter = PerformanceAdapter()

    private val viewModel: AthleteViewModel by viewModels {
        AthleteViewModelFactory(application as App)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAthleteDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        val athleteId = intent.getLongExtra(EXTRA_ATHLETE_ID, -1L)
        if (athleteId <= 0L) {
            Snackbar.make(binding.root, R.string.error_missing_athlete, Snackbar.LENGTH_LONG).show()
            finish()
            return
        }

        binding.recyclerPerformances.adapter = performanceAdapter

        binding.buttonViewGraph.setOnClickListener {
            startActivity(
                Intent(this, PerformanceGraphActivity::class.java)
                    .putExtra(PerformanceGraphActivity.EXTRA_ATHLETE_ID, athleteId)
            )
        }

        binding.fabAddPerformance.setOnClickListener {
            startActivity(
                Intent(this, AddPerformanceActivity::class.java)
                    .putExtra(AddPerformanceActivity.EXTRA_PREFILL_ATHLETE_ID, athleteId)
            )
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.observeAthlete(athleteId).collect { athlete ->
                        if (athlete == null) {
                            finish()
                            return@collect
                        }
                        binding.textName.text = athlete.name
                        binding.textMeta.text = getString(
                            R.string.athlete_list_meta_template,
                            athlete.age,
                            athlete.gender,
                            athlete.primarySport
                        )
                    }
                }
                launch {
                    viewModel.observePerformancesForAthlete(athleteId).collect { list ->
                        binding.textEmptyPerformances.isVisible = list.isEmpty()
                        performanceAdapter.submitList(list)
                    }
                }
            }
        }
    }

    companion object {
        const val EXTRA_ATHLETE_ID = "extra_athlete_id"
    }
}


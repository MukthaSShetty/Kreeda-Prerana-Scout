package com.kreeda.prerana.scout.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.R
import com.kreeda.prerana.scout.data.local.AthleteEntity
import com.kreeda.prerana.scout.databinding.ActivityBatchEntryBinding
import com.kreeda.prerana.scout.viewmodel.AthleteViewModel
import com.kreeda.prerana.scout.viewmodel.AthleteViewModelFactory

class BatchEntryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBatchEntryBinding

    private val viewModel: AthleteViewModel by viewModels {
        AthleteViewModelFactory(application as App)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBatchEntryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.buttonImport.setOnClickListener { importBatch() }
    }

    private fun importBatch() {
        val raw = binding.inputBatch.text?.toString().orEmpty()
        val lines = raw
            .lineSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toList()

        if (lines.isEmpty()) {
            Snackbar.make(binding.root, R.string.batch_entry_empty, Snackbar.LENGTH_LONG).show()
            return
        }

        val genderDefault = getString(R.string.gender_other)

        val athletes = mutableListOf<AthleteEntity>()
        val errors = mutableListOf<String>()

        lines.forEachIndexed { index, line ->
            val parts = line.split(",").map { it.trim() }
            if (parts.size != 3) {
                errors.add(getString(R.string.batch_entry_error_line, index + 1))
                return@forEachIndexed
            }

            val name = parts[0]
            val age = parts[1].toIntOrNull()
            val sport = parts[2]

            if (name.isBlank() || age == null || age <= 0 || age > 120 || sport.isBlank()) {
                errors.add(getString(R.string.batch_entry_error_line, index + 1))
                return@forEachIndexed
            }

            athletes.add(
                AthleteEntity(
                    name = name,
                    age = age,
                    gender = genderDefault,
                    primarySport = sport
                )
            )
        }

        if (athletes.isEmpty()) {
            Snackbar.make(binding.root, R.string.batch_entry_nothing_valid, Snackbar.LENGTH_LONG).show()
            return
        }

        if (errors.isNotEmpty()) {
            Snackbar.make(
                binding.root,
                getString(R.string.batch_entry_partial_warning, errors.size),
                Snackbar.LENGTH_LONG
            ).show()
        }

        binding.buttonImport.isEnabled = false
        viewModel.insertAthletes(athletes) { ids ->
            Snackbar.make(binding.root, getString(R.string.batch_entry_success, ids.size), Snackbar.LENGTH_LONG).show()
            finish()
        }
    }
}


package com.kreeda.prerana.scout.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.os.SystemClock
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.snackbar.Snackbar
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.R
import com.kreeda.prerana.scout.data.local.PerformanceEntity
import com.kreeda.prerana.scout.databinding.ActivityAddPerformanceBinding
import com.kreeda.prerana.scout.viewmodel.AthleteViewModel
import com.kreeda.prerana.scout.viewmodel.AthleteViewModelFactory
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.Locale

class AddPerformanceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPerformanceBinding

    private val viewModel: AthleteViewModel by viewModels {
        AthleteViewModelFactory(application as App)
    }

    private var timerJob: Job? = null
    private var running = false
    private var baseElapsedRealtime: Long = 0L
    private var accumulatedMillis: Long = 0L

    private var selectedAthleteId: Long? = null
    private var selectedDate: LocalDate = LocalDate.now()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPerformanceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        setDisplayedTimeMillis(0L)
        setDisplayedDate(selectedDate)

        binding.buttonStart.setOnClickListener { startTimer() }
        binding.buttonStop.setOnClickListener { stopTimer() }
        binding.buttonReset.setOnClickListener { resetTimer() }

        binding.inputDate.setOnClickListener { openDatePicker() }
        binding.inputDate.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) openDatePicker()
        }

        binding.buttonSavePerformance.setOnClickListener { trySave() }

        val prefillAthleteId = intent.getLongExtra(EXTRA_PREFILL_ATHLETE_ID, -1L).takeIf { it > 0L }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.athletes.collect { athletes ->
                    val labels = athletes.map { it.name }
                    binding.inputAthlete.setAdapter(
                        ArrayAdapter(this@AddPerformanceActivity, android.R.layout.simple_list_item_1, labels)
                    )

                    // Keep current selection if possible
                    val currentId = selectedAthleteId
                    val idxByCurrent = currentId?.let { id -> athletes.indexOfFirst { it.id == id } } ?: -1
                    val idx = when {
                        idxByCurrent >= 0 -> idxByCurrent
                        prefillAthleteId != null -> athletes.indexOfFirst { it.id == prefillAthleteId }
                        else -> -1
                    }

                    if (idx >= 0) {
                        val athlete = athletes[idx]
                        selectedAthleteId = athlete.id
                        binding.inputAthlete.setText(athlete.name, false)
                    }

                    binding.layoutAthlete.isVisible = athletes.isNotEmpty()
                    binding.textNoAthletes.isVisible = athletes.isEmpty()
                }
            }
        }

        binding.inputAthlete.setOnItemClickListener { _, _, position, _ ->
            val list = viewModel.athletes.value
            if (position in list.indices) {
                selectedAthleteId = list[position].id
            }
        }
    }

    override fun onStop() {
        super.onStop()
        // Stop UI updates to avoid leaks; keep accumulated time.
        timerJob?.cancel()
        timerJob = null
        if (running) {
            accumulatedMillis = currentElapsedMillis()
            running = false
            updateButtonStates()
        }
    }

    private fun startTimer() {
        if (running) return
        running = true
        baseElapsedRealtime = SystemClock.elapsedRealtime()
        updateButtonStates()
        timerJob?.cancel()
        timerJob = lifecycleScope.launch {
            while (isActive && running) {
                setDisplayedTimeMillis(currentElapsedMillis())
                delay(50)
            }
        }
    }

    private fun stopTimer() {
        if (!running) return
        accumulatedMillis = currentElapsedMillis()
        running = false
        timerJob?.cancel()
        timerJob = null
        setDisplayedTimeMillis(accumulatedMillis)
        updateButtonStates()
    }

    private fun resetTimer() {
        running = false
        timerJob?.cancel()
        timerJob = null
        accumulatedMillis = 0L
        baseElapsedRealtime = 0L
        setDisplayedTimeMillis(0L)
        updateButtonStates()
    }

    private fun currentElapsedMillis(): Long {
        if (!running) return accumulatedMillis
        val delta = SystemClock.elapsedRealtime() - baseElapsedRealtime
        return (accumulatedMillis + delta).coerceAtLeast(0L)
    }

    private fun setDisplayedTimeMillis(millis: Long) {
        val seconds = millis / 1000.0
        binding.textTimer.text = String.format(Locale.US, "%.2f", seconds)
    }

    private fun updateButtonStates() {
        binding.buttonStart.isEnabled = !running
        binding.buttonStop.isEnabled = running
        binding.buttonReset.isEnabled = !running && accumulatedMillis > 0L
    }

    private fun openDatePicker() {
        val d = selectedDate
        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                selectedDate = LocalDate.of(year, month + 1, dayOfMonth)
                setDisplayedDate(selectedDate)
            },
            d.year,
            d.monthValue - 1,
            d.dayOfMonth
        ).show()
    }

    private fun setDisplayedDate(date: LocalDate) {
        binding.inputDate.setText(date.toString())
    }

    private fun trySave() {
        val athleteId = selectedAthleteId
        if (athleteId == null) {
            Snackbar.make(binding.root, R.string.error_missing_athlete, Snackbar.LENGTH_LONG).show()
            return
        }

        val timeMillis = currentElapsedMillis()
        if (timeMillis <= 0L) {
            Snackbar.make(binding.root, R.string.error_invalid_time, Snackbar.LENGTH_LONG).show()
            return
        }

        val badge = when {
            timeMillis < 5_000L -> "State Level Ready"
            timeMillis < 10_000L -> "District Level Ready"
            else -> "Needs Improvement"
        }

        val distanceText = binding.inputDistance.text?.toString()?.trim().orEmpty()
        val distance = distanceText.takeIf { it.isNotEmpty() }?.toDoubleOrNull()
        if (distanceText.isNotEmpty() && distance == null) {
            Snackbar.make(binding.root, R.string.error_invalid_distance, Snackbar.LENGTH_LONG).show()
            return
        }

        val performance = PerformanceEntity(
            athleteId = athleteId,
            timeMillis = timeMillis,
            distanceMeters = distance,
            dateEpochDay = selectedDate.toEpochDay(),
            badge = badge
        )

        viewModel.insertPerformance(performance) { finish() }
    }

    companion object {
        const val EXTRA_PREFILL_ATHLETE_ID = "extra_prefill_athlete_id"
    }
}


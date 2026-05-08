package com.kreeda.prerana.scout.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.formatter.ValueFormatter
import com.google.android.material.snackbar.Snackbar
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.R
import com.kreeda.prerana.scout.databinding.ActivityPerformanceGraphBinding
import com.kreeda.prerana.scout.viewmodel.AthleteViewModel
import com.kreeda.prerana.scout.viewmodel.AthleteViewModelFactory
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class PerformanceGraphActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPerformanceGraphBinding

    private val viewModel: AthleteViewModel by viewModels {
        AthleteViewModelFactory(application as App)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPerformanceGraphBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        val athleteId = intent.getLongExtra(EXTRA_ATHLETE_ID, -1L)
        if (athleteId <= 0L) {
            Snackbar.make(binding.root, R.string.error_missing_athlete, Snackbar.LENGTH_LONG).show()
            finish()
            return
        }

        setupChart()

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.observePerformancesForAthleteChronological(athleteId).collect { list ->
                    val sorted = list.sortedWith(
                        compareBy({ it.dateEpochDay }, { it.id })
                    )

                    binding.textEmptyGraph.isVisible = sorted.isEmpty()
                    binding.lineChart.isVisible = sorted.isNotEmpty()

                    val dateFormatter = DateTimeFormatter.ofPattern("MM-dd")
                    val xLabels = sorted.map { p ->
                        runCatching { LocalDate.ofEpochDay(p.dateEpochDay).format(dateFormatter) }
                            .getOrDefault("")
                    }

                    // Use the list index as X so points are always spaced correctly.
                    val entries = sorted.mapIndexed { index, performance ->
                        Entry(
                            index.toFloat(),
                            (performance.timeMillis / 1000.0).toFloat()
                        )
                    }

                    updateChart(entries, xLabels)
                }
            }
        }
    }

    private fun setupChart() {
        binding.lineChart.apply {
            description.apply {
                isEnabled = true
                text = getString(R.string.performance_graph)
            }
            legend.isEnabled = false
            setTouchEnabled(true)
            setPinchZoom(true)
            isHighlightPerTapEnabled = false
            isHighlightPerDragEnabled = false
            setNoDataText(getString(R.string.no_performance_data))
            setExtraOffsets(8f, 12f, 8f, 8f)

            axisRight.isEnabled = false

            axisLeft.apply {
                textColor = getColor(R.color.md_theme_light_onSurface)
                axisMinimum = 0f
                setDrawGridLines(true)
                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String =
                        String.format(Locale.US, "%.2f", value)
                }
            }

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                granularity = 1f
                setDrawGridLines(false)
                textColor = getColor(R.color.md_theme_light_onSurface)
                labelRotationAngle = -45f
                setAvoidFirstLastClipping(true)
            }
        }
    }

    private fun updateChart(entries: List<Entry>, xLabels: List<String>) {
        binding.lineChart.xAxis.valueFormatter = IndexAxisValueFormatter(xLabels)

        val dataSet = LineDataSet(entries, getString(R.string.time_seconds)).apply {
            color = getColor(R.color.md_theme_light_primary)
            setCircleColor(getColor(R.color.md_theme_light_secondary))
            circleRadius = 4f
            lineWidth = 2.5f
            mode = LineDataSet.Mode.LINEAR
            setDrawValues(false)
            isHighlightEnabled = false
            setDrawFilled(true)
            fillAlpha = 40
            fillColor = getColor(R.color.md_theme_light_primary)
            highLightColor = getColor(R.color.md_theme_light_onSurface)
        }

        binding.lineChart.data = LineData(dataSet)
        binding.lineChart.xAxis.setLabelCount((entries.size).coerceIn(3, 6), true)
        binding.lineChart.highlightValues(null)
        binding.lineChart.invalidate()
    }

    companion object {
        const val EXTRA_ATHLETE_ID = "extra_athlete_id"
    }
}


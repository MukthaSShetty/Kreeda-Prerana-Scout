package com.kreeda.prerana.scout.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.R
import com.kreeda.prerana.scout.data.local.AthleteEntity
import com.kreeda.prerana.scout.databinding.ActivityAddAthleteBinding
import com.kreeda.prerana.scout.viewmodel.AthleteViewModel
import com.kreeda.prerana.scout.viewmodel.AthleteViewModelFactory

class AddAthleteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddAthleteBinding

    private val viewModel: AthleteViewModel by viewModels {
        AthleteViewModelFactory(application as App)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddAthleteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        val genders = listOf(
            getString(R.string.gender_male),
            getString(R.string.gender_female),
            getString(R.string.gender_other)
        )
        binding.inputGender.setAdapter(
            ArrayAdapter(this, android.R.layout.simple_list_item_1, genders)
        )

        binding.buttonSave.setOnClickListener { trySave() }
    }

    private fun trySave() {
        val name = binding.inputName.text?.toString()?.trim().orEmpty()
        val ageText = binding.inputAge.text?.toString()?.trim().orEmpty()
        val gender = binding.inputGender.text?.toString()?.trim().orEmpty()
        val sport = binding.inputSport.text?.toString()?.trim().orEmpty()

        if (name.isEmpty() || ageText.isEmpty() || gender.isEmpty() || sport.isEmpty()) {
            Snackbar.make(binding.root, R.string.error_fill_all_fields, Snackbar.LENGTH_LONG).show()
            return
        }

        val age = ageText.toIntOrNull()
        if (age == null || age <= 0 || age > 120) {
            Snackbar.make(binding.root, R.string.error_invalid_age, Snackbar.LENGTH_LONG).show()
            return
        }

        val athlete = AthleteEntity(
            name = name,
            age = age,
            gender = gender,
            primarySport = sport
        )

        viewModel.insertAthlete(athlete) { finish() }
    }
}

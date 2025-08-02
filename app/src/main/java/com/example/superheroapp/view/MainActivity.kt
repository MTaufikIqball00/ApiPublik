package com.example.superheroapp.view
/*
Nama : M taufik Ibal
kelas : P.Andro4
Nim : 10122336
Tanggal Pengerjaan Terakhir : 07-30-2025
 */
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.superheroapp.databinding.ActivityMainBinding
import com.example.superheroapp.model.Superhero
import com.example.superheroapp.viewmodel.MainViewModel
import com.example.superheroapp.util.Result
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        

        val superheroId = "413" // Example ID, you can change this
        viewModel.fetchSuperhero(superheroId)

        observeViewModel()

        
    }

    private fun observeViewModel() {
        viewModel.superhero.observe(this) { result ->
            when (result) {
                is Result.Loading -> {
                    
                }

                is Result.Success -> {

                    displaySuperhero(result.data)
                }

                is Result.Error -> {

                    Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun displaySuperhero(superhero: Superhero) {
        // The CollapsingToolbarLayout title can be used if you want the name to appear when collapsed
        binding.collapsingToolbar.title = superhero.name
        
        binding.tvName.text = superhero.name
        binding.tvFullName.text = superhero.fullName
        binding.tvPublisher.text = superhero.publisher
        Glide.with(this)
            .load(superhero.imageUrl)
            .into(binding.ivSuperhero)

        // Powerstats
        binding.tvIntelligenceValue.text = superhero.intelligence
        binding.tvStrengthValue.text = superhero.strength
        binding.tvSpeedValue.text = superhero.speed
        binding.tvDurabilityValue.text = superhero.durability
        binding.tvPowerValue.text = superhero.power
        binding.tvCombatValue.text = superhero.combat

        // Appearance
        binding.tvGender.text = superhero.gender
        binding.tvRace.text = superhero.race
        binding.tvHeight.text = superhero.height
        binding.tvWeight.text = superhero.weight
    }
}
package com.example.mvvmdemo.presentation.ui.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvvmdemo.data.local.Pref
import com.example.mvvmdemo.data.remote.RetrofitClient
import com.example.mvvmdemo.data.repository.UserRepositoryImpl
import com.example.mvvmdemo.databinding.ActivityLanguageListBinding
import com.example.mvvmdemo.domain.model.Language
import com.example.mvvmdemo.domain.usecase.GetLanguagesUseCase
import com.example.mvvmdemo.domain.usecase.GetVehiclesUseCase
import com.example.mvvmdemo.presentation.ui.adapter.LanguageAdapter
import com.example.mvvmdemo.presentation.viewmodel.UiState
import com.example.mvvmdemo.presentation.viewmodel.UserViewModel
import com.example.mvvmdemo.presentation.viewmodel.UserViewModelFactory

class LanguageListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLanguageListBinding

    private val viewModel: UserViewModel by viewModels {
        val repository = UserRepositoryImpl(RetrofitClient.apiService)
        val getLanguagesUseCase = GetLanguagesUseCase(repository)
        val getVehiclesUseCase = GetVehiclesUseCase(repository)
        UserViewModelFactory(getLanguagesUseCase, getVehiclesUseCase)
    }

    private lateinit var adapter: LanguageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLanguageListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeViewModel()

        viewModel.fetchLanguages()
    }

    private fun setupRecyclerView() {
        adapter = LanguageAdapter(emptyList<Language>()) { language ->
            Pref.setStringValue(Pref.PREF_LANGUAGE_CODE, language.code)
            val intent = Intent(this, VehicleListActivity::class.java)
            startActivity(intent)
        }
        binding.rvLanguages.apply {
            layoutManager = LinearLayoutManager(this@LanguageListActivity)
            adapter = this@LanguageListActivity.adapter
        }
    }

    private fun observeViewModel() {
        viewModel.languageState.observe(this) { state ->
            when (state) {
                is UiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }

                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    adapter.updateData(state.data)
                }

                is UiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}

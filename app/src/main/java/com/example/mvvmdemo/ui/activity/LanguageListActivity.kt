package com.example.mvvmdemo.ui.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvmdemo.R
import com.example.mvvmdemo.databinding.ActivityLanguageListBinding
import com.example.mvvmdemo.network.Pref
import com.example.mvvmdemo.network.RetrofitClient
import com.example.mvvmdemo.repository.UserRepository
import com.example.mvvmdemo.ui.adapter.LanguageAdapter
import com.example.mvvmdemo.viewmodel.UiState
import com.example.mvvmdemo.viewmodel.UserViewModel
import com.example.mvvmdemo.viewmodel.UserViewModelFactory

class LanguageListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLanguageListBinding

    private val viewModel: UserViewModel by viewModels {
        UserViewModelFactory(UserRepository(RetrofitClient.apiService))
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
        adapter = LanguageAdapter(emptyList()) { language ->
//          MVVMDemoApp.preferenceManager.saveLanguageCode(language.code)
            Pref.setStringValue(Pref.PREF_LANGUAGE_CODE, language.code)

            val intent = Intent(this, VehicleListActivity::class.java)
            startActivity(intent)
        }
        findViewById<RecyclerView>(R.id.rvLanguages).apply {
            layoutManager = LinearLayoutManager(this@LanguageListActivity)
            adapter = this@LanguageListActivity.adapter
        }
    }

    private fun observeViewModel() {
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        viewModel.languageState.observe(this) { state ->
            when (state) {
                is UiState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                }

                is UiState.Success -> {
                    progressBar.visibility = View.GONE
                    adapter.updateData(state.data)
                }

                is UiState.Error -> {
                    progressBar.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
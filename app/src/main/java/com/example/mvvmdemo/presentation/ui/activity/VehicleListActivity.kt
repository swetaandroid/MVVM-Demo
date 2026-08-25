package com.example.mvvmdemo.presentation.ui.activity

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvvmdemo.data.remote.RetrofitClient
import com.example.mvvmdemo.data.repository.UserRepositoryImpl
import com.example.mvvmdemo.databinding.ActivityVehicleListBinding
import com.example.mvvmdemo.domain.model.Vehicle
import com.example.mvvmdemo.domain.usecase.GetLanguagesUseCase
import com.example.mvvmdemo.domain.usecase.GetVehiclesUseCase
import com.example.mvvmdemo.presentation.ui.adapter.VehicleAdapter
import com.example.mvvmdemo.presentation.viewmodel.UiState
import com.example.mvvmdemo.presentation.viewmodel.UserViewModel
import com.example.mvvmdemo.presentation.viewmodel.UserViewModelFactory

class VehicleListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVehicleListBinding

    private val viewModel: UserViewModel by viewModels {
        val repository = UserRepositoryImpl(RetrofitClient.apiService)
        val getLanguagesUseCase = GetLanguagesUseCase(repository)
        val getVehiclesUseCase = GetVehiclesUseCase(repository)
        UserViewModelFactory(getLanguagesUseCase, getVehiclesUseCase)
    }

    private lateinit var adapter: VehicleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityVehicleListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initView()
    }

    private fun initView() {
        setupRecyclerView()
        observeViewModel()
        viewModel.fetchVehicles()
    }

    private fun setupRecyclerView() {
        adapter = VehicleAdapter(emptyList<Vehicle>())
        binding.rvVehicles.apply {
            layoutManager = LinearLayoutManager(this@VehicleListActivity)
            adapter = this@VehicleListActivity.adapter
        }
    }

    private fun observeViewModel() {
        viewModel.vehicleState.observe(this) { state ->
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
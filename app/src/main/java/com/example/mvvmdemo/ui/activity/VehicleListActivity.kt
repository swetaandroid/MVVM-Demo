package com.example.mvvmdemo.ui.activity

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvvmdemo.databinding.ActivityVehicleListBinding
import com.example.mvvmdemo.network.Pref
import com.example.mvvmdemo.network.RetrofitClient
import com.example.mvvmdemo.repository.UserRepository
import com.example.mvvmdemo.ui.adapter.VehicleAdapter
import com.example.mvvmdemo.viewmodel.UiState
import com.example.mvvmdemo.viewmodel.UserViewModel
import com.example.mvvmdemo.viewmodel.UserViewModelFactory

class VehicleListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVehicleListBinding

    private val viewModel: UserViewModel by viewModels {
        UserViewModelFactory(UserRepository(RetrofitClient.apiService))
    }

    private lateinit var adapter: VehicleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityVehicleListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initView()

    }

    private fun initView(){
        setupRecyclerView()
        observeViewModel()

        viewModel.fetchVehicles()

        println("Language Code: " + Pref.getStringValue(Pref.PREF_LANGUAGE_CODE, ""))
    }


    private fun setupRecyclerView() {
        adapter = VehicleAdapter(emptyList())
        binding.rvVehicles.layoutManager = LinearLayoutManager(this@VehicleListActivity)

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
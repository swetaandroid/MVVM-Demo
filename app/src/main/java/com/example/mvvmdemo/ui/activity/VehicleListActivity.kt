package com.example.mvvmdemo.ui.activity

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvmdemo.R
import com.example.mvvmdemo.network.RetrofitClient
import com.example.mvvmdemo.repository.UserRepository
import com.example.mvvmdemo.ui.adapter.VehicleAdapter
import com.example.mvvmdemo.viewmodel.UiState
import com.example.mvvmdemo.viewmodel.UserViewModel
import com.example.mvvmdemo.viewmodel.UserViewModelFactory

class VehicleListActivity : AppCompatActivity() {

    private val viewModel: UserViewModel by viewModels {
        UserViewModelFactory(UserRepository(RetrofitClient.apiService))
    }

    private lateinit var adapter: VehicleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_vehicle_list)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        observeViewModel()

        viewModel.fetchVehicles()
    }

    private fun setupRecyclerView() {
        adapter = VehicleAdapter(emptyList())
        findViewById<RecyclerView>(R.id.rvVehicles).apply {
            layoutManager = LinearLayoutManager(this@VehicleListActivity)
            adapter = this@VehicleListActivity.adapter
        }
    }

    private fun observeViewModel() {
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        viewModel.vehicleState.observe(this) { state ->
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
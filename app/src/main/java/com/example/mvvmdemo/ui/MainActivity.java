package com.example.mvvmdemo.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mvvmdemo.R;
import com.example.mvvmdemo.db.AppDatabase;
import com.example.mvvmdemo.repository.LanguageRepository;
import com.example.mvvmdemo.viewmodel.LanguageViewModel;
import com.example.mvvmdemo.viewmodel.LanguageViewModelFactory;
import com.example.mvvmdemo.viewmodel.UiState;
import com.example.mvvmdemo.network.RetrofitClient;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private LanguageViewModel viewModel;
    private LanguageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        setupRecyclerView();
        setupViewModel();
        observeViewModel();

        viewModel.refreshLanguages();
    }

    private void setupRecyclerView() {
        adapter = new LanguageAdapter(new ArrayList<>());
        RecyclerView rvLanguages = findViewById(R.id.rvLanguages);
        rvLanguages.setLayoutManager(new LinearLayoutManager(this));
        rvLanguages.setAdapter(adapter);
    }

    private void setupViewModel() {
        AppDatabase database = AppDatabase.getDatabase(this);
        LanguageRepository repository = new LanguageRepository(RetrofitClient.INSTANCE.getApiService(), database.languageDao());
        LanguageViewModelFactory factory = new LanguageViewModelFactory(repository);
        viewModel = new ViewModelProvider(this, factory).get(LanguageViewModel.class);
    }

    private void observeViewModel() {
        ProgressBar progressBar = findViewById(R.id.progressBar);

        viewModel.getLanguages().observe(this, languages -> {
            adapter.updateData(languages);
        });

        viewModel.getRefreshState().observe(this, state -> {
            if (state instanceof UiState.Loading) {
                if (adapter.getItemCount() == 0) {
                    progressBar.setVisibility(View.VISIBLE);
                }
            } else if (state instanceof UiState.Success) {
                progressBar.setVisibility(View.GONE);
            } else if (state instanceof UiState.Error) {
                progressBar.setVisibility(View.GONE);
                String message = ((UiState.Error) state).getMessage();
                Toast.makeText(this, "Network Error: " + message + ". Showing offline data.", Toast.LENGTH_LONG).show();
            }
        });
    }
}

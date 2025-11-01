package com.example.footballapp.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.footballapp.R;
import com.example.footballapp.data.FootballApiService;
import com.example.footballapp.data.RetrofitClient;
import com.example.footballapp.model.StandingsResponse;
import com.example.footballapp.model.StandingTable;
import java.util.Objects;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StandingsActivity extends AppCompatActivity {
    public static final String EXTRA_COMPETITION_ID = "EXTRA_COMPETITION_ID";
    private StandingsAdapter adapter;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_standings);

        Toolbar toolbar = findViewById(R.id.toolbarStandings);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        progressBar = findViewById(R.id.progressBarStandings);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewStandings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StandingsAdapter(this);
        recyclerView.setAdapter(adapter);

        int competitionId = getIntent().getIntExtra(EXTRA_COMPETITION_ID, -1);
        if (competitionId != -1) {
            fetchStandings(competitionId);
        } else {
            Toast.makeText(this, "ID de competición no encontrado.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void fetchStandings(int competitionId) {
        progressBar.setVisibility(View.VISIBLE);
        FootballApiService service = RetrofitClient.getApiService();
        Call<StandingsResponse> call = service.getStandings(competitionId);

        call.enqueue(new Callback<StandingsResponse>() {
            @Override
            public void onResponse(Call<StandingsResponse> call, Response<StandingsResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null && response.body().getStandings() != null) {
                    // Show total standings
                    for (StandingTable table : response.body().getStandings()) {
                        if ("TOTAL".equals(table.getType())) {
                            adapter.setStandings(table.getTable());
                            break;
                        }
                    }
                    getSupportActionBar().setTitle(response.body().getCompetition().getName());
                } else {
                    Toast.makeText(StandingsActivity.this, "Error al cargar la clasificación.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<StandingsResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(StandingsActivity.this, "Fallo de conexión.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

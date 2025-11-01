package com.example.footballapp.ui;

import android.content.Intent;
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
import com.example.footballapp.model.Competition;
import com.example.footballapp.model.Team;
import com.example.footballapp.model.TeamResponse;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Objects;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TeamListActivity extends AppCompatActivity implements TeamAdapter.OnTeamClickListener {

    public static final String EXTRA_COMPETITION = "EXTRA_COMPETITION";
    private TeamAdapter adapter;
    private ProgressBar progressBar;
    private Competition competition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_list);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        progressBar = findViewById(R.id.progressBarTeams);
        FloatingActionButton fab = findViewById(R.id.fabStandings);

        competition = (Competition) getIntent().getSerializableExtra(EXTRA_COMPETITION);
        if (competition != null) {
            Objects.requireNonNull(getSupportActionBar()).setTitle(competition.getName());
            fetchTeams(competition.getId());
        } else {
            Toast.makeText(this, "Error: No se pudo cargar la competición.", Toast.LENGTH_LONG).show();
            finish();
        }

        fab.setOnClickListener(v -> {
            Intent intent = new Intent(TeamListActivity.this, StandingsActivity.class);
            intent.putExtra(StandingsActivity.EXTRA_COMPETITION_ID, competition.getId());
            startActivity(intent);
        });

        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);

        RecyclerView recyclerView = findViewById(R.id.recyclerViewTeams);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TeamAdapter(this, this);
        recyclerView.setAdapter(adapter);
    }

    private void fetchTeams(int competitionId) {
        progressBar.setVisibility(View.VISIBLE);
        FootballApiService service = RetrofitClient.getApiService();
        Call<TeamResponse> call = service.getTeams(competitionId);

        call.enqueue(new Callback<TeamResponse>() {
            @Override
            public void onResponse(Call<TeamResponse> call, Response<TeamResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setTeamList(response.body().getTeams());
                } else {
                    Toast.makeText(TeamListActivity.this, "Error al cargar los equipos.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TeamResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(TeamListActivity.this, "Fallo de conexión. Verifique su red.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public void onTeamClick(Team team) {
        Intent intent = new Intent(this, TeamDetailActivity.class);
        intent.putExtra(TeamDetailActivity.EXTRA_TEAM_ID, team.getId());
        startActivity(intent);
    }
}

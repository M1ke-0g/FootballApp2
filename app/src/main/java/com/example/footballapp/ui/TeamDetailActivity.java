package com.example.footballapp.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.footballapp.R;
import com.example.footballapp.data.FootballApiService;
import com.example.footballapp.data.RetrofitClient;
import com.example.footballapp.model.Player;
import com.example.footballapp.model.Team;
import com.google.android.material.appbar.CollapsingToolbarLayout;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TeamDetailActivity extends AppCompatActivity {
    public static final String EXTRA_TEAM_ID = "team_id";
    private PlayerAdapter playerAdapter;
    private ProgressBar progressBar;
    private ImageView crestImageView;
    private TextView teamNameTextView;
    private CollapsingToolbarLayout collapsingToolbarLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_detail);

        Toolbar toolbar = findViewById(R.id.toolbarDetail);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        collapsingToolbarLayout = findViewById(R.id.collapsingToolbar);
        crestImageView = findViewById(R.id.imageViewTeamCrestDetail);
        teamNameTextView = findViewById(R.id.textViewTeamNameDetail);
        progressBar = findViewById(R.id.progressBarDetail);
        RecyclerView playersRecyclerView = findViewById(R.id.recyclerViewPlayers);

        // Configure RecyclerView
        playersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        playerAdapter = new PlayerAdapter(this);
        playersRecyclerView.setAdapter(playerAdapter);

        // Get team ID from intent and fetch data
        int teamId = getIntent().getIntExtra(EXTRA_TEAM_ID, -1);
        if (teamId != -1) {
            fetchTeamDetails(teamId);
        } else {
            Toast.makeText(this, "ID de equipo no encontrado.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void fetchTeamDetails(int teamId) {
        progressBar.setVisibility(View.VISIBLE);
        FootballApiService service = RetrofitClient.getApiService();
        Call<Team> call = service.getTeamDetails(teamId);

        call.enqueue(new Callback<Team>() {
            @Override
            public void onResponse(Call<Team> call, Response<Team> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    Team team = response.body();
                    collapsingToolbarLayout.setTitle(team.getName());
                    teamNameTextView.setText(team.getName());
                    Glide.with(TeamDetailActivity.this)
                            .load(team.getCrest())
                            .into(crestImageView);

                    List<Player> squad = team.getSquad();
                    if (squad != null && !squad.isEmpty()) {
                        List<Player> validSquad = squad.stream().filter(Objects::nonNull).collect(Collectors.toList());
                        playerAdapter.setPlayerList(validSquad);
                    } else {
                        Toast.makeText(TeamDetailActivity.this, "No se encontraron jugadores.", Toast.LENGTH_SHORT).show();
                        playerAdapter.setPlayerList(Collections.emptyList());
                    }
                } else {
                    Toast.makeText(TeamDetailActivity.this, "Error al cargar detalles del equipo.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Team> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(TeamDetailActivity.this, "Fallo de conexión.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

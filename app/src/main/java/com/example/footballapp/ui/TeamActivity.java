package com.example.footballapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.footballapp.R;
import com.example.footballapp.data.FootballApiService;
import com.example.footballapp.data.RetrofitClient;
import com.example.footballapp.model.Team;
import com.example.footballapp.model.TeamResponse;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TeamActivity extends AppCompatActivity implements TeamAdapter.OnTeamClickListener {

    public static final String EXTRA_COMPETITION_ID = "competition_id";
    private RecyclerView recyclerView;
    private TeamAdapter adapter;
    private int competitionId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teams);

        recyclerView = findViewById(R.id.recyclerViewTeams);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TeamAdapter(this, this);
        recyclerView.setAdapter(adapter);

        competitionId = getIntent().getIntExtra(EXTRA_COMPETITION_ID, -1);

        if (competitionId != -1) {
            fetchTeams();
        } else {
            Toast.makeText(this, "ID de competición no encontrado.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void fetchTeams() {
        FootballApiService service = RetrofitClient.getApiService();
        Call<TeamResponse> call = service.getTeams(competitionId);

        call.enqueue(new Callback<TeamResponse>() {
            @Override
            public void onResponse(Call<TeamResponse> call, Response<TeamResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Team> teams = response.body().getTeams();
                    if (teams != null && !teams.isEmpty()) {
                        adapter.setTeamList(teams);
                        if(response.body().getCompetition() != null && getSupportActionBar() != null) {
                            getSupportActionBar().setTitle(response.body().getCompetition().getName());
                        }
                    } else {
                        Toast.makeText(TeamActivity.this, "No se encontraron equipos para esta competición.", Toast.LENGTH_LONG).show();
                    }
                } else {
                    Log.e("API_CALL", "Error en la respuesta de equipos: " + response.code());
                    Toast.makeText(TeamActivity.this, "Error al cargar los equipos.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TeamResponse> call, Throwable t) {
                Log.e("API_CALL", "Fallo de red en equipos: " + t.getMessage());
                Toast.makeText(TeamActivity.this, "Fallo de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onTeamClick(Team team) {
        Intent intent = new Intent(this, TeamDetailActivity.class);
        intent.putExtra(TeamDetailActivity.EXTRA_TEAM_ID, team.getId());
        startActivity(intent);
    }
}
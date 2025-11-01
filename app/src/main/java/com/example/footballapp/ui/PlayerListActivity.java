package com.example.footballapp.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.footballapp.R;
import com.example.footballapp.data.FootballApiService;
import com.example.footballapp.data.RetrofitClient;
import com.example.footballapp.model.Player;
import com.example.footballapp.model.Team;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PlayerListActivity extends AppCompatActivity {

    private static final String TAG = "PlayerListActivity";
    public static final String EXTRA_TEAM_ID = "team_id";
    public static final String EXTRA_TEAM_NAME = "team_name";

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView titleTextView;
    private PlayersAdapter playerAdapter; // Corregido de PlayerAdapter a PlayersAdapter

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_list);

        recyclerView = findViewById(R.id.recyclerViewPlayers);
        progressBar = findViewById(R.id.progressBarPlayers);
        titleTextView = findViewById(R.id.tvTeamName);

        int teamId = getIntent().getIntExtra(EXTRA_TEAM_ID, -1);
        String teamName = getIntent().getStringExtra(EXTRA_TEAM_NAME);

        if (teamName != null) {
            titleTextView.setText(teamName + " - Jugadores");
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        playerAdapter = new PlayersAdapter(this); // Corregido de PlayerAdapter a PlayersAdapter
        recyclerView.setAdapter(playerAdapter);

        if (teamId != -1) {
            fetchPlayers(teamId);
        } else {
            Toast.makeText(this, "ID de equipo no válido.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void fetchPlayers(int teamId) {
        progressBar.setVisibility(View.VISIBLE);
        FootballApiService apiService = RetrofitClient.getRetrofitInstance().create(FootballApiService.class);

        apiService.getTeamDetails(teamId).enqueue(new Callback<Team>() {
            @Override
            public void onResponse(Call<Team> call, Response<Team> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    // Verificación robusta: nos aseguramos de que la lista squad exista.
                    List<Player> players = response.body().getSquad();
                    if (players != null) {
                        // Filtramos cualquier jugador nulo dentro de la lista.
                        List<Player> nonNullPlayers = players.stream().filter(Objects::nonNull).collect(Collectors.toList());
                        if (!nonNullPlayers.isEmpty()) {
                            playerAdapter.setPlayerList(nonNullPlayers);
                        } else {
                            Toast.makeText(PlayerListActivity.this, "El equipo no tiene jugadores registrados.", Toast.LENGTH_LONG).show();
                        }
                    } else {
                        // Si la lista 'squad' es nula, lo manejamos como un caso sin jugadores.
                        Toast.makeText(PlayerListActivity.this, "No hay información de jugadores para este equipo.", Toast.LENGTH_LONG).show();
                        playerAdapter.setPlayerList(Collections.emptyList()); // Pasamos una lista vacía para limpiar la vista
                    }
                } else {
                    Log.e(TAG, "Error en la respuesta de la API: " + response.code());
                    Toast.makeText(PlayerListActivity.this, "Error al cargar jugadores: " + response.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Team> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Log.e(TAG, "Fallo de red: " + t.getMessage());
                Toast.makeText(PlayerListActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}

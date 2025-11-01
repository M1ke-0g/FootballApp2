package com.example.footballapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.footballapp.R;
import com.example.footballapp.data.FootballApiService;
import com.example.footballapp.data.RetrofitClient;
import com.example.footballapp.model.Competition;
import com.example.footballapp.model.CompetitionResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements CompetitionAdapter.OnCompetitionClickListener, SearchView.OnQueryTextListener {
    private RecyclerView recyclerView;
    private CompetitionAdapter adapter;
    private SearchView searchView;
    private ProgressBar progressBar;
    private List<Competition> fullCompetitionList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView = findViewById(R.id.recyclerViewCompetitions);
        searchView = findViewById(R.id.searchViewCompetitions);
        progressBar = findViewById(R.id.progressBar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CompetitionAdapter(this, this);
        recyclerView.setAdapter(adapter);

        searchView.setOnQueryTextListener(this);

        fetchCompetitions();
    }

    private void fetchCompetitions() {
        progressBar.setVisibility(View.VISIBLE);
        FootballApiService service = RetrofitClient.getApiService();
        Call<CompetitionResponse> call = service.getCompetitions();

        call.enqueue(new Callback<CompetitionResponse>() {
            @Override
            public void onResponse(Call<CompetitionResponse> call, Response<CompetitionResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null && response.body().getCompetitions() != null) {
                    fullCompetitionList.clear();
                    fullCompetitionList.addAll(response.body().getCompetitions());
                    adapter.setCompetitionList(new ArrayList<>(fullCompetitionList)); // Mostrar la lista completa inicialmente
                } else {
                    Log.e("API_CALL", "Respuesta no exitosa o cuerpo vacío: " + response.code());
                    Toast.makeText(MainActivity.this, "Error al cargar las competencias.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CompetitionResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Log.e("API_CALL", "Fallo de conexión a la red: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Fallo de conexión. Verifique su red.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onCompetitionClick(Competition competition) {
        Intent intent = new Intent(this, TeamListActivity.class);
        intent.putExtra(TeamListActivity.EXTRA_COMPETITION, competition);
        startActivity(intent);
    }

    @Override
    public boolean onQueryTextSubmit(String query) {
        return false; // Dejar que el SearchView maneje el evento de envío
    }

    @Override
    public boolean onQueryTextChange(String newText) {
        // Filtrar la lista en tiempo real mientras el usuario escribe
        List<Competition> filteredList = fullCompetitionList.stream()
                .filter(c -> c.getName().toLowerCase().contains(newText.toLowerCase()))
                .collect(Collectors.toList());
        adapter.setCompetitionList(filteredList);
        return true;
    }
}

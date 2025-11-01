package com.example.footballapp.data;

import com.example.footballapp.BuildConfig;
import com.example.footballapp.model.CompetitionResponse;
import com.example.footballapp.model.StandingsResponse;
import com.example.footballapp.model.Team;
import com.example.footballapp.model.TeamResponse;
import com.example.footballapp.util.Constants;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Path;

public interface FootballApiService {

    String AUTH_HEADER = Constants.HEADER_TOKEN + ": " + BuildConfig.API_KEY;

    @Headers(AUTH_HEADER)
    @GET("competitions")
    Call<CompetitionResponse> getCompetitions();

    @Headers(AUTH_HEADER)
    @GET("competitions/{id}/teams")
    Call<TeamResponse> getTeams(@Path("id") int competitionId);

    @Headers(AUTH_HEADER)
    @GET("teams/{id}")
    Call<Team> getTeamDetails(@Path("id") int teamId);

    @Headers(AUTH_HEADER)
    @GET("competitions/{id}/standings")
    Call<StandingsResponse> getStandings(@Path("id") int competitionId);
}

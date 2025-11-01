package com.example.footballapp.model;

import java.util.List;

public class StandingsResponse {
    private Competition competition;
    private List<StandingTable> standings;

    // Getters
    public Competition getCompetition() { return competition; }
    public List<StandingTable> getStandings() { return standings; }
}

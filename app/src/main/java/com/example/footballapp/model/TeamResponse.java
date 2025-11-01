package com.example.footballapp.model;

import java.util.List;

// Clase wrapper que contiene la lista real de Teams
public class TeamResponse {

    // Este campo 'teams' debe coincidir con la clave JSON que devuelve la API
    private List<Team> teams;
    private Competition competition; // Puede ser útil tener la info de la competencia

    // Getters
    public List<Team> getTeams() {
        return teams;
    }

    public Competition getCompetition() {
        return competition;
    }
}
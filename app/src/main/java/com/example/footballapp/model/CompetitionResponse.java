package com.example.footballapp.model;

import java.util.List;

// Clase wrapper que contiene la lista real de Competitions
public class CompetitionResponse {

    // Este campo 'competitions' debe coincidir con la clave JSON que devuelve la API
    private List<Competition> competitions;

    // Getter
    public List<Competition> getCompetitions() {
        return competitions;
    }
}
package com.example.footballapp.model;

public class Standing {
    private int position;
    private Team team;
    private int playedGames;
    private int won;
    private int draw;
    private int lost;
    private int points;

    // Getters
    public int getPosition() { return position; }
    public Team getTeam() { return team; }
    public int getPlayedGames() { return playedGames; }
    public int getWon() { return won; }
    public int getDraw() { return draw; }
    public int getLost() { return lost; }
    public int getPoints() { return points; }
}

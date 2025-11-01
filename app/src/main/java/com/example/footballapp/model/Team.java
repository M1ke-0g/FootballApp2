package com.example.footballapp.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public class Team {
    private int id;
    private String name;
    @SerializedName("crest")
    private String crest;
    private Area area;
    private List<Player> squad;

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCrest() { return crest; }
    public Area getArea() { return area; }
    public List<Player> getSquad() { return squad; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return id == team.id &&
                Objects.equals(name, team.name) &&
                Objects.equals(crest, team.crest) &&
                Objects.equals(area, team.area) &&
                Objects.equals(squad, team.squad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, crest, area, squad);
    }
}
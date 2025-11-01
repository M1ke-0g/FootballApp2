package com.example.footballapp.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Objects;

// Serializable permite pasar el objeto entre actividades de Android
public class Competition implements Serializable {
    private int id;
    private Area area;
    private String name;
    private String code;

    private String emblem;

    // Getters
    public int getId() {
        return id;
    }

    public Area getArea() {
        return area;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getEmblem() {
        return emblem;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Competition that = (Competition) o;
        return id == that.id &&
                Objects.equals(area, that.area) &&
                Objects.equals(name, that.name) &&
                Objects.equals(code, that.code) &&
                Objects.equals(emblem, that.emblem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, area, name, code, emblem);
    }
}
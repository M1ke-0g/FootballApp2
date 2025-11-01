package com.example.footballapp.model;

import java.io.Serializable;
import java.util.Objects;

// Esta clase representa la región o país asociado a un equipo
public class Area implements Serializable {
    private int id;
    private String name;
    private String code;
    private String flag;

    // Constructor vacío
    public Area() {}

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getFlag() {
        return flag;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Area area = (Area) o;
        return id == area.id &&
                Objects.equals(name, area.name) &&
                Objects.equals(code, area.code) &&
                Objects.equals(flag, area.flag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, code, flag);
    }
}
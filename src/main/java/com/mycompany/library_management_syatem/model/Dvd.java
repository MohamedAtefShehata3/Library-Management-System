package com.mycompany.library_management_syatem.model;

import java.util.List;

public final class Dvd extends LibraryItem {
    private final String director;
    private final int durationMinutes;

    public Dvd(String title, String director, int durationMinutes, int year) {
        super(title, year, List.of());
        this.director = director;
        this.durationMinutes = durationMinutes;
    }

    public String getDirector() { return director; }
    public int getDurationMinutes() { return durationMinutes; }

    @Override public String getType() { return "DVD"; }
    @Override public String idPrefix() { return "DV"; }

    @Override
    public String describe() {
        return String.format("\"%s\" directed by %s | %d min | %d", getTitle(), director, durationMinutes, getYear());
    }
}

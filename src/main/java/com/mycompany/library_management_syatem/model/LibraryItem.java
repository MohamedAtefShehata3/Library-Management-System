package com.mycompany.library_management_syatem.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class of everything the library lends out.
 * It is also the PROTOTYPE contract: items can be cloned (see com.mycompany.library_management_syatem.prototype.ItemRegistry).
 */
public abstract class LibraryItem implements Cloneable {
    private String id;
    private final String title;
    private final int year;
    private boolean available = true;
    private List<String> tags;

    protected LibraryItem(String title, int year, List<String> tags) {
        this.title = title;
        this.year = year;
        this.tags = new ArrayList<>(tags);
    }

    public abstract String getType();
    public abstract String idPrefix();
    public abstract String describe();

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public List<String> getTags() { return List.copyOf(tags); }

    /** The id is assigned once, by the Library singleton. */
    public void assignId(String id) {
        if (this.id != null) throw new IllegalStateException("Item already has id " + this.id);
        this.id = id;
    }

    /** Prototype pattern: deep-copies mutable state, and resets identity so the copy is a NEW item. */
    @Override
    public LibraryItem clone() {
        try {
            LibraryItem copy = (LibraryItem) super.clone();
            copy.id = null;
            copy.available = true;
            copy.tags = new ArrayList<>(this.tags);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %-8s %s%s", id, getType(), describe(), available ? "" : "  (ON LOAN)");
    }
}

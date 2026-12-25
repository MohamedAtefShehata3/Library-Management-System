package com.mycompany.library_management_syatem.factory;

import com.mycompany.library_management_syatem.model.LibraryItem;

import java.util.Map;

/**
 * FACTORY METHOD - the creator.
 * The template method registerItem() is fixed; subclasses decide WHICH concrete item to create.
 * Adding a new item type = adding a new subclass (Open/Closed principle), nothing else changes.
 */
public abstract class ItemFactory {

    /** The factory method. */
    protected abstract LibraryItem createItem(Map<String, String> data);

    public final LibraryItem create(Map<String, String> data) {
        LibraryItem item = createItem(data);
        if (item.getTitle() == null || item.getTitle().isBlank())
            throw new IllegalArgumentException("title is required");
        return item;
    }

    /** Small lookup so the UI only needs the type name entered by the user. */
    public static ItemFactory forType(String type) {
        return switch (type.trim().toLowerCase()) {
            case "book" -> new BookFactory();
            case "magazine" -> new MagazineFactory();
            case "dvd" -> new DvdFactory();
            default -> throw new IllegalArgumentException("Unknown item type: " + type + " (book / magazine / dvd)");
        };
    }

    protected static String req(Map<String, String> d, String key) {
        String v = d.get(key);
        if (v == null || v.isBlank()) throw new IllegalArgumentException("Missing field: " + key);
        return v.trim();
    }

    protected static int num(Map<String, String> d, String key, int def) {
        String v = d.get(key);
        if (v == null || v.isBlank()) return def;
        try { return Integer.parseInt(v.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(key + " must be a number"); }
    }
}

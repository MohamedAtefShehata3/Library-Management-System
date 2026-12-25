package com.mycompany.library_management_syatem.prototype;

import com.mycompany.library_management_syatem.model.LibraryItem;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * PROTOTYPE registry - keeps ready-made "master" items and hands out clones.
 * Perfect for libraries: 5 physical copies of the same textbook share the same data,
 * so we describe it once and clone it instead of re-entering everything.
 */
public class ItemRegistry {
    private final Map<String, LibraryItem> prototypes = new TreeMap<>();

    public void register(String key, LibraryItem prototype) {
        prototypes.put(key.toLowerCase(), prototype);
    }

    public LibraryItem newCopy(String key) {
        LibraryItem proto = prototypes.get(key.toLowerCase());
        if (proto == null) throw new IllegalArgumentException("No prototype registered under: " + key);
        return proto.clone();
    }

    public Set<String> keys() { return prototypes.keySet(); }
}

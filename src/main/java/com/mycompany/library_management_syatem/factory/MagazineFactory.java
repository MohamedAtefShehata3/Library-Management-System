package com.mycompany.library_management_syatem.factory;

import com.mycompany.library_management_syatem.model.LibraryItem;
import com.mycompany.library_management_syatem.model.Magazine;

import java.time.Year;
import java.util.Map;

public class MagazineFactory extends ItemFactory {
    @Override
    protected LibraryItem createItem(Map<String, String> d) {
        return new Magazine(req(d, "title"), num(d, "issue", 1),
                d.getOrDefault("publisher", "Unknown"), num(d, "year", Year.now().getValue()));
    }
}

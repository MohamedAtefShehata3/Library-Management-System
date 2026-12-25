package com.mycompany.library_management_syatem.factory;

import com.mycompany.library_management_syatem.model.Dvd;
import com.mycompany.library_management_syatem.model.LibraryItem;

import java.time.Year;
import java.util.Map;

public class DvdFactory extends ItemFactory {
    @Override
    protected LibraryItem createItem(Map<String, String> d) {
        return new Dvd(req(d, "title"), d.getOrDefault("director", "Unknown"),
                num(d, "minutes", 0), num(d, "year", Year.now().getValue()));
    }
}

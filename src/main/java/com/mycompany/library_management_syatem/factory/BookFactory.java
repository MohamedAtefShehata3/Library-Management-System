package com.mycompany.library_management_syatem.factory;

import com.mycompany.library_management_syatem.model.Book;
import com.mycompany.library_management_syatem.model.LibraryItem;

import java.util.Map;

public class BookFactory extends ItemFactory {
    @Override
    protected LibraryItem createItem(Map<String, String> d) {
        // Factory Method delegating the complex construction to the Builder
        Book.Builder b = Book.builder(req(d, "title"), req(d, "author"), req(d, "isbn"));
        if (d.containsKey("publisher")) b.publisher(d.get("publisher"));
        if (d.containsKey("category")) b.category(d.get("category"));
        if (d.containsKey("year")) b.year(num(d, "year", 0));
        if (d.containsKey("pages")) b.pages(num(d, "pages", 0));
        return b.build();
    }
}

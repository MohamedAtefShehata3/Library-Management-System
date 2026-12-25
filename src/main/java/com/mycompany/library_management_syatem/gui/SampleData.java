package com.mycompany.library_management_syatem.gui;

import com.mycompany.library_management_syatem.core.Library;
import com.mycompany.library_management_syatem.factory.ItemFactory;
import com.mycompany.library_management_syatem.membership.MembershipFactory;
import com.mycompany.library_management_syatem.model.Book;
import com.mycompany.library_management_syatem.prototype.ItemRegistry;

import java.util.Map;

/** Loads a few records so the GUI can be demonstrated quickly. */
final class SampleData {
    private SampleData() { }

    static void load() {
        Library lib = Library.getInstance();
        lib.addItem(ItemFactory.forType("book").create(Map.of(
                "title", "Clean Code", "author", "Robert C. Martin", "isbn", "9780132350884",
                "publisher", "Prentice Hall", "category", "Software", "year", "2008", "pages", "464")));
        lib.addItem(ItemFactory.forType("magazine").create(Map.of(
                "title", "National Geographic", "issue", "12", "publisher", "NatGeo Society", "year", "2024")));
        lib.addItem(ItemFactory.forType("dvd").create(Map.of(
                "title", "Inception", "director", "Christopher Nolan", "minutes", "148", "year", "2010")));

        Book dp = Book.builder("Design Patterns", "Erich Gamma et al.", "9780201633610")
                .publisher("Addison-Wesley").category("Software").year(1994).pages(395).tag("GoF").build();
        ItemRegistry registry = new ItemRegistry();
        registry.register("dp", dp);
        for (int i = 0; i < 3; i++) lib.addItem(registry.newCopy("dp"));

        lib.addMember(MembershipFactory.forType("student").createMember("Sara Ali", "sara@mail.com"));
        lib.addMember(MembershipFactory.forType("faculty").createMember("Dr. Omar", "omar@uni.edu"));
        lib.addMember(MembershipFactory.forType("public").createMember("Hany Samir", "hany@mail.com"));
    }
}

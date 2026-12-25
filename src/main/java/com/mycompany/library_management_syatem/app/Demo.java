package com.mycompany.library_management_syatem.app;

import com.mycompany.library_management_syatem.core.AuditLogger;
import com.mycompany.library_management_syatem.core.Library;
import com.mycompany.library_management_syatem.core.LibraryService;
import com.mycompany.library_management_syatem.factory.ItemFactory;
import com.mycompany.library_management_syatem.membership.MembershipFactory;
import com.mycompany.library_management_syatem.model.*;
import com.mycompany.library_management_syatem.prototype.ItemRegistry;

import java.time.LocalDate;
import java.util.Map;

/** Scripted walkthrough that shows each of the 5 patterns in action. Run the project with the argument "demo" */
public final class Demo {
    private Demo() { }

    public static void run() {
        Library lib = Library.getInstance();
        LibraryService service = new LibraryService();

        System.out.println("=== 1) SINGLETON ===");
        System.out.println("Library.getInstance() == Library.getInstance()  ->  "
                + (Library.getInstance() == Library.getInstance()));
        System.out.println("AuditLogger.getInstance() == AuditLogger.getInstance()  ->  "
                + (AuditLogger.getInstance() == AuditLogger.getInstance()));

        System.out.println("\n=== 2) FACTORY METHOD ===");
        lib.addItem(ItemFactory.forType("book").create(Map.of(
                "title", "Clean Code", "author", "Robert C. Martin", "isbn", "9780132350884",
                "publisher", "Prentice Hall", "category", "Software", "year", "2008", "pages", "464")));
        lib.addItem(ItemFactory.forType("magazine").create(Map.of(
                "title", "National Geographic", "issue", "12", "publisher", "NatGeo Society", "year", "2024")));
        lib.addItem(ItemFactory.forType("dvd").create(Map.of(
                "title", "Inception", "director", "Christopher Nolan", "minutes", "148", "year", "2010")));
        lib.getItems().forEach(System.out::println);

        System.out.println("\n=== 3) BUILDER ===");
        Book designPatterns = Book.builder("Design Patterns", "Erich Gamma et al.", "9780201633610")
                .publisher("Addison-Wesley").category("Software").year(1994).pages(395)
                .tag("GoF").tag("OOP").build();
        System.out.println(designPatterns.describe());
        try {
            Book.builder("", "Nobody", "123").build();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid book rejected by builder: " + e.getMessage());
        }

        System.out.println("\n=== 4) PROTOTYPE ===");
        ItemRegistry registry = new ItemRegistry();
        registry.register("design-patterns", designPatterns);
        for (int i = 0; i < 3; i++) lib.addItem(registry.newCopy("design-patterns"));
        lib.getItems().stream().filter(i -> i.getTitle().equals("Design Patterns")).forEach(System.out::println);

        System.out.println("\n=== 5) ABSTRACT FACTORY ===");
        Member sara = lib.addMember(MembershipFactory.forType("student").createMember("Sara Ali", "sara@mail.com"));
        Member dr = lib.addMember(MembershipFactory.forType("faculty").createMember("Dr. Omar", "omar@uni.edu"));
        Member guest = lib.addMember(MembershipFactory.forType("public").createMember("Guest Hany", "hany@mail.com"));
        lib.getMembers().forEach(System.out::println);

        System.out.println("\n=== Borrow / Return with member-specific rules ===");
        LocalDate today = LocalDate.now();
        Loan l1 = service.borrow(sara.getId(), "BK-001", today);
        System.out.println("Borrowed: " + l1);
        try {
            service.borrow(dr.getId(), "BK-001", today);
        } catch (RuntimeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        service.borrow(guest.getId(), "MG-002", today);
        service.borrow(guest.getId(), "DV-003", today);
        try {
            service.borrow(guest.getId(), "BK-004", today);
        } catch (RuntimeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        Loan back = service.giveBack("BK-001", today.plusDays(20));   // student: due in 14 days -> 6 days late
        System.out.println("Returned late: " + back);

        System.out.println("\n=== Audit log ===");
        AuditLogger.getInstance().getEntries().forEach(System.out::println);
    }
}

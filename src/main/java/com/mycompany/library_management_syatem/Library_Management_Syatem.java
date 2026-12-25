package com.mycompany.library_management_syatem;

import com.mycompany.library_management_syatem.app.Demo;
import com.mycompany.library_management_syatem.core.AuditLogger;
import com.mycompany.library_management_syatem.core.Library;
import com.mycompany.library_management_syatem.core.LibraryService;
import com.mycompany.library_management_syatem.factory.ItemFactory;
import com.mycompany.library_management_syatem.gui.MainFrame;
import com.mycompany.library_management_syatem.membership.MembershipFactory;
import com.mycompany.library_management_syatem.model.*;
import com.mycompany.library_management_syatem.prototype.ItemRegistry;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/** Console UI.  Run the project = interactive menu, run with argument "demo" = scripted demo. */
public class Library_Management_Syatem {
    private static final Library library = Library.getInstance();
    private static final LibraryService service = new LibraryService();
    private static final ItemRegistry registry = new ItemRegistry();
    private static final Scanner in = new Scanner(System.in);

    /** No argument = Swing GUI.  "console" = text menu.  "demo" = scripted walkthrough of the 5 patterns. */
    public static void main(String[] args) {
        String mode = args.length > 0 ? args[0].toLowerCase() : "gui";
        switch (mode) {
            case "demo" -> Demo.run();
            case "console" -> runConsole();
            default -> MainFrame.launch();
        }
    }

    private static void runConsole() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = ask("Choose");
            if (choice == null) break;                       // end of input
            try {
                switch (choice.trim()) {
                    case "1" -> addItem();
                    case "2" -> registerPrototype();
                    case "3" -> addCopies();
                    case "4" -> addMember();
                    case "5" -> print(library.getItems(), "No items yet.");
                    case "6" -> print(library.getMembers(), "No members yet.");
                    case "7" -> borrow();
                    case "8" -> giveBack();
                    case "9" -> print(service.search(ask("Keyword")), "No matches.");
                    case "10" -> print(service.activeLoans(), "No active loans.");
                    case "11" -> AuditLogger.getInstance().getEntries().forEach(System.out::println);
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            } catch (RuntimeException e) {
                System.out.println("!! " + e.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println("""

                ===== Library Management System =====
                 1) Add item            (Factory Method + Builder)
                 2) Save item as prototype   (Prototype)
                 3) Add copies from prototype (Prototype)
                 4) Register member     (Abstract Factory)
                 5) List items          6) List members
                 7) Borrow item         8) Return item
                 9) Search              10) Active loans
                11) Audit log (Singleton)   0) Exit""");
    }

    private static void addItem() {
        String type = ask("Type (book/magazine/dvd)");
        ItemFactory factory = ItemFactory.forType(type);
        Map<String, String> data = new HashMap<>();
        for (String field : fieldsFor(type)) {
            String v = ask("  " + field + (field.equals("title") || field.equals("author") || field.equals("isbn") ? "" : " (optional)"));
            if (v != null && !v.isBlank()) data.put(field, v);
        }
        LibraryItem item = library.addItem(factory.create(data));
        System.out.println("Added: " + item);
    }

    private static String[] fieldsFor(String type) {
        return switch (type.trim().toLowerCase()) {
            case "book" -> new String[]{"title", "author", "isbn", "publisher", "category", "year", "pages"};
            case "magazine" -> new String[]{"title", "issue", "publisher", "year"};
            default -> new String[]{"title", "director", "minutes", "year"};
        };
    }

    private static void registerPrototype() {
        String id = ask("Item id to use as prototype");
        LibraryItem item = library.findItem(id).orElseThrow(() -> new IllegalArgumentException("Unknown item: " + id));
        String key = ask("Prototype key (e.g. java-textbook)");
        registry.register(key, item);
        System.out.println("Registered prototype '" + key + "'.");
    }

    private static void addCopies() {
        System.out.println("Available prototypes: " + registry.keys());
        String key = ask("Prototype key");
        int n = Integer.parseInt(ask("How many copies"));
        for (int i = 0; i < n; i++) System.out.println("Added: " + library.addItem(registry.newCopy(key)));
    }

    private static void addMember() {
        MembershipFactory f = MembershipFactory.forType(ask("Membership (student/faculty/public)"));
        Member m = library.addMember(f.createMember(ask("Name"), ask("Email")));
        System.out.println("Registered: " + m);
    }

    private static void borrow() {
        Loan loan = service.borrow(ask("Member id"), ask("Item id"), LocalDate.now());
        System.out.println("OK. Due date: " + loan.getDueDate());
    }

    private static void giveBack() {
        Loan loan = service.giveBack(ask("Item id"), LocalDate.now());
        System.out.println("Returned." + (loan.getFine() > 0 ? String.format(" Late fine: %.2f", loan.getFine()) : " No fine."));
    }

    private static void print(Iterable<?> list, String emptyMsg) {
        boolean any = false;
        for (Object o : list) { System.out.println(o); any = true; }
        if (!any) System.out.println(emptyMsg);
    }

    private static String ask(String label) {
        System.out.print(label + ": ");
        return in.hasNextLine() ? in.nextLine().trim() : null;
    }
}

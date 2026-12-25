package com.mycompany.library_management_syatem.model;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

/** A book. Built through the BUILDER pattern: Book.builder(...).year(..).publisher(..).build(). */
public final class Book extends LibraryItem {
    private final String isbn;
    private final String author;
    private final String publisher;
    private final String category;
    private final int pages;

    private Book(Builder b) {
        super(b.title, b.year, b.tags);
        this.isbn = b.isbn;
        this.author = b.author;
        this.publisher = b.publisher;
        this.category = b.category;
        this.pages = b.pages;
    }

    public static Builder builder(String title, String author, String isbn) {
        return new Builder(title, author, isbn);
    }

    public String getIsbn() { return isbn; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public String getCategory() { return category; }
    public int getPages() { return pages; }

    @Override public String getType() { return "Book"; }
    @Override public String idPrefix() { return "BK"; }

    @Override
    public String describe() {
        return String.format("\"%s\" by %s | ISBN %s | %s | %s | %d | %d pages%s",
                getTitle(), author, isbn, category, publisher, getYear(), pages,
                getTags().isEmpty() ? "" : " | tags " + getTags());
    }

    // ------------------------------------------------------------------ Builder
    public static final class Builder {
        // required
        private final String title, author, isbn;
        // optional, with sensible defaults
        private String publisher = "Unknown";
        private String category = "General";
        private int year = Year.now().getValue();
        private int pages = 0;
        private final List<String> tags = new ArrayList<>();

        private Builder(String title, String author, String isbn) {
            this.title = title;
            this.author = author;
            this.isbn = isbn;
        }

        public Builder publisher(String publisher) { this.publisher = publisher; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder year(int year) { this.year = year; return this; }
        public Builder pages(int pages) { this.pages = pages; return this; }
        public Builder tag(String tag) { this.tags.add(tag); return this; }

        /** Validates everything in one place so a Book can never exist in an invalid state. */
        public Book build() {
            if (isBlank(title) || isBlank(author) || isBlank(isbn))
                throw new IllegalArgumentException("title, author and isbn are required");
            if (year < 1450 || year > Year.now().getValue())
                throw new IllegalArgumentException("invalid year: " + year);
            if (pages < 0) throw new IllegalArgumentException("pages cannot be negative");
            return new Book(this);
        }

        private static boolean isBlank(String s) { return s == null || s.isBlank(); }
    }
}

package com.mycompany.library_management_syatem.model;

import java.util.List;

public final class Magazine extends LibraryItem {
    private final int issueNumber;
    private final String publisher;

    public Magazine(String title, int issueNumber, String publisher, int year) {
        super(title, year, List.of());
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    public int getIssueNumber() { return issueNumber; }
    public String getPublisher() { return publisher; }

    @Override public String getType() { return "Magazine"; }
    @Override public String idPrefix() { return "MG"; }

    @Override
    public String describe() {
        return String.format("\"%s\" issue #%d | %s | %d", getTitle(), issueNumber, publisher, getYear());
    }
}

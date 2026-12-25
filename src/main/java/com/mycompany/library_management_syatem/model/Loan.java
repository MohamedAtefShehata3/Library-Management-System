package com.mycompany.library_management_syatem.model;

import java.time.LocalDate;

public final class Loan {
    private final LibraryItem item;
    private final Member member;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;

    public Loan(LibraryItem item, Member member, LocalDate borrowDate, LocalDate dueDate) {
        this.item = item;
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public LibraryItem getItem() { return item; }
    public Member getMember() { return member; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getFine() { return fine; }
    public boolean isActive() { return returnDate == null; }

    public void close(LocalDate returnDate, double fine) {
        this.returnDate = returnDate;
        this.fine = fine;
    }

    @Override
    public String toString() {
        return String.format("%s -> %s | borrowed %s | due %s%s",
                item.getId(), member.getName(), borrowDate, dueDate,
                isActive() ? "" : " | returned " + returnDate + (fine > 0 ? String.format(" | fine %.2f", fine) : ""));
    }
}

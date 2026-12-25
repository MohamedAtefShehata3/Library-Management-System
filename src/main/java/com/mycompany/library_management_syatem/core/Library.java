package com.mycompany.library_management_syatem.core;

import com.mycompany.library_management_syatem.model.LibraryItem;
import com.mycompany.library_management_syatem.model.Loan;
import com.mycompany.library_management_syatem.model.Member;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * SINGLETON #1 - the one and only library "database".
 * Thread-safe lazy initialisation with double-checked locking.
 */
public final class Library {
    private static volatile Library instance;

    private final Map<String, LibraryItem> items = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final List<Loan> loans = new ArrayList<>();
    private final AtomicInteger itemSeq = new AtomicInteger();
    private final AtomicInteger memberSeq = new AtomicInteger();

    private Library() { }   // nobody else can instantiate it

    public static Library getInstance() {
        Library local = instance;
        if (local == null) {
            synchronized (Library.class) {
                local = instance;
                if (local == null) {
                    instance = local = new Library();
                }
            }
        }
        return local;
    }

    public synchronized LibraryItem addItem(LibraryItem item) {
        item.assignId(item.idPrefix() + "-" + String.format("%03d", itemSeq.incrementAndGet()));
        items.put(item.getId(), item);
        AuditLogger.getInstance().log("ITEM_ADDED " + item.getId() + " " + item.getTitle());
        return item;
    }

    public synchronized Member addMember(Member member) {
        member.assignId(member.idPrefix() + "-" + String.format("%03d", memberSeq.incrementAndGet()));
        members.put(member.getId(), member);
        AuditLogger.getInstance().log("MEMBER_ADDED " + member.getId() + " " + member.getName());
        return member;
    }

    public synchronized void addLoan(Loan loan) { loans.add(loan); }

    public synchronized Optional<LibraryItem> findItem(String id) { return Optional.ofNullable(items.get(id)); }
    public synchronized Optional<Member> findMember(String id) { return Optional.ofNullable(members.get(id)); }

    public synchronized List<LibraryItem> getItems() { return List.copyOf(items.values()); }
    public synchronized List<Member> getMembers() { return List.copyOf(members.values()); }
    public synchronized List<Loan> getLoans() { return List.copyOf(loans); }
}

package com.mycompany.library_management_syatem.model;

import com.mycompany.library_management_syatem.membership.BorrowingPolicy;
import com.mycompany.library_management_syatem.membership.FeePolicy;

/** A library member. Concrete subclasses are PRODUCTS of the Abstract Factory (com.mycompany.library_management_syatem.membership). */
public abstract class Member {
    private String id;
    private final String name;
    private final String email;
    private final BorrowingPolicy borrowingPolicy;
    private final FeePolicy feePolicy;

    protected Member(String name, String email, BorrowingPolicy borrowingPolicy, FeePolicy feePolicy) {
        this.name = name;
        this.email = email;
        this.borrowingPolicy = borrowingPolicy;
        this.feePolicy = feePolicy;
    }

    public abstract String getType();
    public abstract String idPrefix();

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public BorrowingPolicy getBorrowingPolicy() { return borrowingPolicy; }
    public FeePolicy getFeePolicy() { return feePolicy; }

    public void assignId(String id) {
        if (this.id != null) throw new IllegalStateException("Member already has id " + this.id);
        this.id = id;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-8s %s <%s> | max %d items, %d days",
                id, getType(), name, email, borrowingPolicy.maxItems(), borrowingPolicy.loanDays());
    }
}

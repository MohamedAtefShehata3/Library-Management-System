package com.mycompany.library_management_syatem.membership;

/** Abstract product B: how many items and for how long. */
public interface BorrowingPolicy {
    int maxItems();
    int loanDays();
}

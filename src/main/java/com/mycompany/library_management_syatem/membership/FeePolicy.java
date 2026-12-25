package com.mycompany.library_management_syatem.membership;

/** Abstract product C: how late returns are charged. */
public interface FeePolicy {
    double calculateFine(long overdueDays);
}

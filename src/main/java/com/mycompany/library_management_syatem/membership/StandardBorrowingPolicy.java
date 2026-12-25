package com.mycompany.library_management_syatem.membership;

public record StandardBorrowingPolicy(int maxItems, int loanDays) implements BorrowingPolicy { }

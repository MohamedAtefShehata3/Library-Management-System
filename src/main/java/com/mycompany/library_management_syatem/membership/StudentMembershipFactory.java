package com.mycompany.library_management_syatem.membership;

import com.mycompany.library_management_syatem.model.Member;

public class StudentMembershipFactory implements MembershipFactory {
    @Override public Member createMember(String name, String email) {
        return new StudentMember(name, email, createBorrowingPolicy(), createFeePolicy());
    }
    @Override public BorrowingPolicy createBorrowingPolicy() { return new StandardBorrowingPolicy(3, 14); }
    @Override public FeePolicy createFeePolicy() { return new PerDayFeePolicy(0.50, 10.0); }
}

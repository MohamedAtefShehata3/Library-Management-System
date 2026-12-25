package com.mycompany.library_management_syatem.membership;

import com.mycompany.library_management_syatem.model.Member;

public class FacultyMembershipFactory implements MembershipFactory {
    @Override public Member createMember(String name, String email) {
        return new FacultyMember(name, email, createBorrowingPolicy(), createFeePolicy());
    }
    @Override public BorrowingPolicy createBorrowingPolicy() { return new StandardBorrowingPolicy(10, 30); }
    @Override public FeePolicy createFeePolicy() { return new PerDayFeePolicy(0.25, 5.0); }
}

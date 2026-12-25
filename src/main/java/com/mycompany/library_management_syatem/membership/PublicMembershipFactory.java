package com.mycompany.library_management_syatem.membership;

import com.mycompany.library_management_syatem.model.Member;

public class PublicMembershipFactory implements MembershipFactory {
    @Override public Member createMember(String name, String email) {
        return new PublicMember(name, email, createBorrowingPolicy(), createFeePolicy());
    }
    @Override public BorrowingPolicy createBorrowingPolicy() { return new StandardBorrowingPolicy(2, 7); }
    @Override public FeePolicy createFeePolicy() { return new PerDayFeePolicy(1.00, 20.0); }
}

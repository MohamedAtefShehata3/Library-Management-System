package com.mycompany.library_management_syatem.membership;

import com.mycompany.library_management_syatem.model.Member;

/**
 * ABSTRACT FACTORY - creates a whole FAMILY of related objects
 * (Member + BorrowingPolicy + FeePolicy) that must always match each other.
 * You can never end up with a Student member holding the Public fee policy.
 */
public interface MembershipFactory {
    Member createMember(String name, String email);
    BorrowingPolicy createBorrowingPolicy();
    FeePolicy createFeePolicy();

    static MembershipFactory forType(String type) {
        return switch (type.trim().toLowerCase()) {
            case "student" -> new StudentMembershipFactory();
            case "faculty" -> new FacultyMembershipFactory();
            case "public" -> new PublicMembershipFactory();
            default -> throw new IllegalArgumentException("Unknown membership: " + type + " (student / faculty / public)");
        };
    }
}

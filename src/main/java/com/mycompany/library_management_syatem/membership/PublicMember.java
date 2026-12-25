package com.mycompany.library_management_syatem.membership;

import com.mycompany.library_management_syatem.model.Member;

public final class PublicMember extends Member {
    PublicMember(String name, String email, BorrowingPolicy b, FeePolicy f) { super(name, email, b, f); }
    @Override public String getType() { return "Public"; }
    @Override public String idPrefix() { return "PB"; }
}

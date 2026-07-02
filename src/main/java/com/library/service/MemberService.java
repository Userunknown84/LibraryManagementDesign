package com.library.service;

import com.library.model.Member;

import java.util.List;

/**
 * Handles member registration and lookup. Kept independent of book/issue
 * logic so member-management rules can evolve on their own.
 */
public interface MemberService {

    Member registerMember(String name, String email);

    Member getMember(String memberId);

    List<Member> getAllMembers();
}

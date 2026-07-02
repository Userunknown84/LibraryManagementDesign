package com.library.repository;

import com.library.model.Member;

import java.util.List;
import java.util.Optional;

/**
 * Abstraction over member storage, mirroring BookRepository's role for
 * the Member entity (Interface Segregation: kept separate from
 * BookRepository so consumers only depend on the methods they need).
 */
public interface MemberRepository {

    void save(Member member);

    Optional<Member> findById(String memberId);

    List<Member> findAll();
}

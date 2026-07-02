package com.library.service.impl;

import com.library.exception.MemberNotFoundException;
import com.library.model.Member;
import com.library.repository.MemberRepository;
import com.library.service.MemberService;

import java.util.List;
import java.util.UUID;

public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public Member registerMember(String name, String email) {
        String id = UUID.randomUUID().toString();
        Member member = new Member(id, name, email);
        memberRepository.save(member);
        return member;
    }

    @Override
    public Member getMember(String memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
}

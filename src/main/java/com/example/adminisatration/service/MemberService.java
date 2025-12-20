package com.example.adminisatration.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.adminisatration.dto.MemberDTO;
import com.example.adminisatration.model.Association;
import com.example.adminisatration.model.Member;
import com.example.adminisatration.repository.MemberRepository;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member createUser(String email, String name, String lastName, Association asso) {
        Member member = new Member();
        member.setEmail(email);
        member.setName(name);
        member.setLastName(lastName);
        member.setAssociation(asso);
        return memberRepository.save(member);
    }

    public List<MemberDTO> getMembers() {
        List<MemberDTO> l = new ArrayList<>();
         memberRepository.findAll().forEach( member -> l.add(new MemberDTO(member)));
        return l;
    }
}

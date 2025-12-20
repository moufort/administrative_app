package com.example.adminisatration.dto;

import com.example.adminisatration.model.Member;

public record MemberDTO(String name,String lastName,String email,long association_id) {

    public MemberDTO( Member member){
        this(member.getName(), member.getLastName(), member.getEmail(), member.getAssociation().getId());
    }
    
}

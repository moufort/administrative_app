package com.example.adminisatration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.adminisatration.dto.MemberDTO;
import com.example.adminisatration.model.Member;
import com.example.adminisatration.service.MemberService;

@RestController
public class MemberController {

    @Autowired
    private MemberService memberService;

    /**
    * Read - Get all member
    * @return - An Iterable object of Member full filled
    */
    @GetMapping("/members")
    public Iterable<MemberDTO> getMembers() {
        return memberService.getMembers();
    }

}
package com.example.adminisatration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.adminisatration.model.Association;
import com.example.adminisatration.model.Member;
import com.example.adminisatration.service.AssociationService;
import com.example.adminisatration.service.MemberService;

@RestController
public class AssociationController {

    @Autowired
    private AssociationService associationService;

    /**
    * Read - Get all member
    * @return - An Iterable object of Member full filled
    */
    @GetMapping("/associations")
    public Iterable<Association> getAssociations() {
        return associationService.getAssociations();
    }

}
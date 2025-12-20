package com.example.adminisatration.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.adminisatration.model.Association;
import com.example.adminisatration.repository.AssociationRepository;

@Service
public class AssociationService {

    private final AssociationRepository associationRepository;

    public AssociationService(AssociationRepository associationRepository) {
        this.associationRepository = associationRepository;
    }

    public Association createUser(String email, String password) {
        Association asso = new Association();
        asso.setEmail(email);
        asso.setPassword(password);
        return associationRepository.save(asso);
    }

    public List<Association> getAssociations() {
        return associationRepository.findAll();
    }
}

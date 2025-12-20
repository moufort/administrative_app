package com.example.adminisatration.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.adminisatration.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {}

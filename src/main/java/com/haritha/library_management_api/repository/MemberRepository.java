package com.haritha.library_management_api.repository;

import com.haritha.library_management_api.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByEmail(String email);

    List<Member> findByNameContainingIgnoreCase(String name);

    boolean existsByEmailAndIdNot(String email, Long id);
}


package com.turkcell.libary_management_ddd.domain.repository;

import com.turkcell.libary_management_ddd.domain.model.Member;
import com.turkcell.libary_management_ddd.domain.model.MemberId;

import java.util.List;
import java.util.Optional;


public interface MemberRepository {
    
    /**
     * Save a member
     */
    Member save(Member member);
    
    /**
     * Find member by ID
     */
    Optional<Member> findById(MemberId memberId);
    
    /**
     * Find member by email
     */
    Optional<Member> findByEmail(String email);
    
    /**
     * Find all members
     */
    List<Member> findAll();
    
    /**
     * Find active members
     */
    List<Member> findActiveMembers();
    
    /**
     * Delete a member
     */
    void delete(MemberId memberId);
}

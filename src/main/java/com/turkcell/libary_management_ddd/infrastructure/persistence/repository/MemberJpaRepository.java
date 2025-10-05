package com.turkcell.libary_management_ddd.infrastructure.persistence.repository;

import com.turkcell.libary_management_ddd.infrastructure.persistence.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for MemberEntity
 */
@Repository
public interface MemberJpaRepository extends JpaRepository<MemberEntity, Long> {
    
    Optional<MemberEntity> findByMemberId(String memberId);
    
    Optional<MemberEntity> findByEmail(String email);
    
    List<MemberEntity> findByStatus(String status);
}

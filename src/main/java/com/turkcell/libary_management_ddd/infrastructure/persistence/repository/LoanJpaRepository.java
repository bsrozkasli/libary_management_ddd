package com.turkcell.libary_management_ddd.infrastructure.persistence.repository;

import com.turkcell.libary_management_ddd.infrastructure.persistence.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for LoanEntity
 */
@Repository
public interface LoanJpaRepository extends JpaRepository<LoanEntity, Long> {
    
    Optional<LoanEntity> findByLoanId(String loanId);
    
    List<LoanEntity> findByMemberId(String memberId);
    
    List<LoanEntity> findByMemberIdAndStatus(String memberId, String status);
    
    List<LoanEntity> findByStatus(String status);
}

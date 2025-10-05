package com.turkcell.libary_management_ddd.domain.repository;

import com.turkcell.libary_management_ddd.domain.model.Loan;
import com.turkcell.libary_management_ddd.domain.model.LoanId;
import com.turkcell.libary_management_ddd.domain.model.MemberId;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    
    /**
     * Save a loan
     */
    Loan save(Loan loan);
    
    /**
     * Find loan by ID
     */
    Optional<Loan> findById(LoanId loanId);
    
    /**
     * Find all loans for a member
     */
    List<Loan> findByMemberId(MemberId memberId);
    
    /**
     * Find active loans for a member
     */
    List<Loan> findActiveByMemberId(MemberId memberId);
    
    /**
     * Find all loans
     */
    List<Loan> findAll();
    
    /**
     * Delete a loan
     */
    void delete(LoanId loanId);
}

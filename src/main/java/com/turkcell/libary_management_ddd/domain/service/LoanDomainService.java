package com.turkcell.libary_management_ddd.domain.service;

import com.turkcell.libary_management_ddd.domain.model.Loan;
import com.turkcell.libary_management_ddd.domain.model.LoanStatus;
import com.turkcell.libary_management_ddd.domain.model.Member;
import com.turkcell.libary_management_ddd.domain.model.MemberId;
import com.turkcell.libary_management_ddd.domain.repository.LoanRepository;
import com.turkcell.libary_management_ddd.domain.repository.MemberRepository;

import java.time.LocalDate;
import java.util.List;


public class LoanDomainService {
    
    private final LoanRepository loanRepository;
    private final MemberRepository memberRepository;
    
    public LoanDomainService(LoanRepository loanRepository, MemberRepository memberRepository) {
        this.loanRepository = loanRepository;
        this.memberRepository = memberRepository;
    }
    
    /**
     * Check if a member can request a new loan
     * Business rule: Member must be active and not have more than 3 active loans
     */
    public boolean canMemberRequestLoan(MemberId memberId) {
        // Check if member exists and is active
        Member member = memberRepository.findById(memberId)
            .orElseThrow(() -> new IllegalArgumentException("Member not found"));
        
        if (!member.isActive()) {
            return false;
        }
        
        // Check active loan count
        List<Loan> activeLoans = loanRepository.findActiveByMemberId(memberId);
        return activeLoans.size() < 3; // Maximum 3 active loans
    }
    
    /**
     * Check if a loan can be extended
     * Business rule: Loan must be active and not already extended more than 2 times
     */
    public boolean canExtendLoan(Loan loan) {
        return loan.getStatus() == LoanStatus.ACTIVE && 
               loan.getExtensionCount() < 2;
    }
    
    /**
     * Process overdue loans
     * Business rule: Mark active loans as overdue if past due date
     */
    public void processOverdueLoans() {
        List<Loan> allLoans = loanRepository.findAll();
        LocalDate currentDate = LocalDate.now();
        
        for (Loan loan : allLoans) {
            if (loan.isOverdue(currentDate)) {
                loan.markAsOverdue();
                loanRepository.save(loan);
            }
        }
    }
    
    /**
     * Get member's loan history
     */
    public List<Loan> getMemberLoanHistory(MemberId memberId) {
        return loanRepository.findByMemberId(memberId);
    }
}

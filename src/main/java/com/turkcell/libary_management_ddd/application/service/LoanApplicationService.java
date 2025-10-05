package com.turkcell.libary_management_ddd.application.service;

import com.turkcell.libary_management_ddd.application.dto.CreateLoanRequest;
import com.turkcell.libary_management_ddd.application.dto.LoanDto;
import com.turkcell.libary_management_ddd.application.dto.MemberDto;
import com.turkcell.libary_management_ddd.domain.exception.DomainException;
import com.turkcell.libary_management_ddd.domain.model.*;
import com.turkcell.libary_management_ddd.domain.repository.LoanRepository;
import com.turkcell.libary_management_ddd.domain.repository.MemberRepository;
import com.turkcell.libary_management_ddd.domain.service.LoanDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
public class LoanApplicationService {
    
    private final LoanRepository loanRepository;
    private final MemberRepository memberRepository;
    private final LoanDomainService loanDomainService;
    
    public LoanApplicationService(LoanRepository loanRepository, 
                                MemberRepository memberRepository,
                                LoanDomainService loanDomainService) {
        this.loanRepository = loanRepository;
        this.memberRepository = memberRepository;
        this.loanDomainService = loanDomainService;
    }
    
    /**
     * Request a new loan
     */
    public LoanDto requestLoan(CreateLoanRequest request) {
        // Convert to domain objects
        MemberId memberId = MemberId.of(request.getMemberId());
        BookId bookId = BookId.of(request.getBookId());
        
        // Check if member can request loan
        if (!loanDomainService.canMemberRequestLoan(memberId)) {
            throw new DomainException("Member cannot request a new loan. Check if member is active and has less than 3 active loans.");
        }
        
        // Create new loan
        Loan loan = Loan.request(bookId, memberId);
        
        // Save loan
        Loan savedLoan = loanRepository.save(loan);
        
        // Convert to DTO and return
        return convertToDto(savedLoan);
    }
    
    /**
     * Approve a loan
     */
    public void approveLoan(String loanId) {
        LoanId id = LoanId.of(loanId);
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new DomainException("Loan not found"));
        
        loan.approve();
        loanRepository.save(loan);
    }
    
    /**
     * Activate a loan (when book is given to member)
     */
    public void activateLoan(String loanId) {
        LoanId id = LoanId.of(loanId);
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new DomainException("Loan not found"));
        
        loan.activate();
        loanRepository.save(loan);
    }
    
    /**
     * Return a loan
     */
    public void returnLoan(String loanId) {
        LoanId id = LoanId.of(loanId);
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new DomainException("Loan not found"));
        
        loan.returnBook(LocalDate.now());
        loanRepository.save(loan);
    }
    
    /**
     * Extend a loan
     */
    public void extendLoan(String loanId, int days) {
        LoanId id = LoanId.of(loanId);
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new DomainException("Loan not found"));
        
        if (!loanDomainService.canExtendLoan(loan)) {
            throw new DomainException("Loan cannot be extended. Check if loan is active and has not exceeded maximum extensions.");
        }
        
        loan.extend(days);
        loanRepository.save(loan);
    }
    
    /**
     * Get loan by ID
     */
    @Transactional(readOnly = true)
    public LoanDto getLoanById(String loanId) {
        LoanId id = LoanId.of(loanId);
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new DomainException("Loan not found"));
        
        return convertToDto(loan);
    }
    
    /**
     * Get all loans for a member
     */
    @Transactional(readOnly = true)
    public List<LoanDto> getMemberLoans(String memberId) {
        MemberId id = MemberId.of(memberId);
        List<Loan> loans = loanRepository.findByMemberId(id);
        
        return loans.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all loans
     */
    @Transactional(readOnly = true)
    public List<LoanDto> getAllLoans() {
        List<Loan> loans = loanRepository.findAll();
        
        return loans.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    /**
     * Process overdue loans
     */
    public void processOverdueLoans() {
        loanDomainService.processOverdueLoans();
    }
    
    /**
     * Convert Loan domain object to LoanDto
     */
    private LoanDto convertToDto(Loan loan) {
        return new LoanDto(
            loan.getId().getValue(),
            loan.getBookId().getValue(),
            loan.getMemberId().getValue(),
            loan.getStatus().name(),
            loan.getRequestDate(),
            loan.getDueDate(),
            loan.getReturnDate(),
            loan.getExtensionCount()
        );
    }
}

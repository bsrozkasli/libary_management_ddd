package com.turkcell.libary_management_ddd.presentation.controller;

import com.turkcell.libary_management_ddd.application.dto.CreateLoanRequest;
import com.turkcell.libary_management_ddd.application.dto.LoanDto;
import com.turkcell.libary_management_ddd.application.service.LoanApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "*")
public class LoanController {
    
    private final LoanApplicationService loanApplicationService;
    
    public LoanController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }
    
    /**
     * Request a new loan
     */
    @PostMapping
    public ResponseEntity<LoanDto> requestLoan(@Valid @RequestBody CreateLoanRequest request) {
        LoanDto loan = loanApplicationService.requestLoan(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(loan);
    }
    
    /**
     * Approve a loan
     */
    @PutMapping("/{loanId}/approve")
    public ResponseEntity<Void> approveLoan(@PathVariable String loanId) {
        loanApplicationService.approveLoan(loanId);
        return ResponseEntity.ok().build();
    }
    
    /**
     * Activate a loan
     */
    @PutMapping("/{loanId}/activate")
    public ResponseEntity<Void> activateLoan(@PathVariable String loanId) {
        loanApplicationService.activateLoan(loanId);
        return ResponseEntity.ok().build();
    }
    
    /**
     * Return a loan
     */
    @PutMapping("/{loanId}/return")
    public ResponseEntity<Void> returnLoan(@PathVariable String loanId) {
        loanApplicationService.returnLoan(loanId);
        return ResponseEntity.ok().build();
    }
    
    /**
     * Extend a loan
     */
    @PutMapping("/{loanId}/extend")
    public ResponseEntity<Void> extendLoan(@PathVariable String loanId, @RequestParam int days) {
        loanApplicationService.extendLoan(loanId, days);
        return ResponseEntity.ok().build();
    }
    
    /**
     * Get loan by ID
     */
    @GetMapping("/{loanId}")
    public ResponseEntity<LoanDto> getLoanById(@PathVariable String loanId) {
        LoanDto loan = loanApplicationService.getLoanById(loanId);
        return ResponseEntity.ok(loan);
    }
    
    /**
     * Get all loans for a member
     */
    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<LoanDto>> getMemberLoans(@PathVariable String memberId) {
        List<LoanDto> loans = loanApplicationService.getMemberLoans(memberId);
        return ResponseEntity.ok(loans);
    }
    
    /**
     * Get all loans
     */
    @GetMapping
    public ResponseEntity<List<LoanDto>> getAllLoans() {
        List<LoanDto> loans = loanApplicationService.getAllLoans();
        return ResponseEntity.ok(loans);
    }
    
    /**
     * Process overdue loans
     */
    @PostMapping("/process-overdue")
    public ResponseEntity<Void> processOverdueLoans() {
        loanApplicationService.processOverdueLoans();
        return ResponseEntity.ok().build();
    }
}

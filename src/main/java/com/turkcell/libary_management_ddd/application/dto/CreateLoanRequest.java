package com.turkcell.libary_management_ddd.application.dto;

import jakarta.validation.constraints.NotBlank;


public class CreateLoanRequest {
    
    @NotBlank(message = "Member ID is required")
    private String memberId;
    
    @NotBlank(message = "Book ID is required")
    private String bookId;

    // Default constructor
    public CreateLoanRequest() {}

    // Constructor with fields
    public CreateLoanRequest(String memberId, String bookId) {
        this.memberId = memberId;
        this.bookId = bookId;
    }

    // Getters and Setters
    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    @Override
    public String toString() {
        return "CreateLoanRequest{" +
                "memberId='" + memberId + '\'' +
                ", bookId='" + bookId + '\'' +
                '}';
    }
}

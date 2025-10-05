package com.turkcell.libary_management_ddd.application.dto;

import java.time.LocalDate;

public class LoanDto {
    private String loanId;
    private String bookId;
    private String memberId;
    private String status;
    private LocalDate requestDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private int extensionCount;

    // Default constructor
    public LoanDto() {}

    // Constructor with all fields
    public LoanDto(String loanId, String bookId, String memberId, String status, 
                   LocalDate requestDate, LocalDate dueDate, LocalDate returnDate, int extensionCount) {
        this.loanId = loanId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.status = status;
        this.requestDate = requestDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.extensionCount = extensionCount;
    }

    // Getters and Setters
    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public int getExtensionCount() { return extensionCount; }
    public void setExtensionCount(int extensionCount) { this.extensionCount = extensionCount; }

    @Override
    public String toString() {
        return "LoanDto{" +
                "loanId='" + loanId + '\'' +
                ", bookId='" + bookId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", status='" + status + '\'' +
                ", requestDate=" + requestDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", extensionCount=" + extensionCount +
                '}';
    }
}

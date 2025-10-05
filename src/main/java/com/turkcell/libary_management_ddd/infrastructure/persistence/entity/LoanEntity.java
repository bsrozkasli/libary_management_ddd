package com.turkcell.libary_management_ddd.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
@Table(name = "loans")
public class LoanEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "loan_id", unique = true, nullable = false)
    private String loanId;
    
    @Column(name = "book_id", nullable = false)
    private String bookId;
    
    @Column(name = "member_id", nullable = false)
    private String memberId;
    
    @Column(name = "request_date", nullable = false)
    private LocalDate requestDate;
    
    @Column(name = "due_date")
    private LocalDate dueDate;
    
    @Column(name = "return_date")
    private LocalDate returnDate;
    
    @Column(name = "status", nullable = false)
    private String status;
    
    @Column(name = "extension_count")
    private Integer extensionCount;

    // Default constructor
    public LoanEntity() {}

    // Constructor with all fields
    public LoanEntity(String loanId, String bookId, String memberId, LocalDate requestDate, 
                     LocalDate dueDate, LocalDate returnDate, String status, Integer extensionCount) {
        this.loanId = loanId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.requestDate = requestDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
        this.extensionCount = extensionCount;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getExtensionCount() { return extensionCount; }
    public void setExtensionCount(Integer extensionCount) { this.extensionCount = extensionCount; }
}

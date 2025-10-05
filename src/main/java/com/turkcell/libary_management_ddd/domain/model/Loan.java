package com.turkcell.libary_management_ddd.domain.model;

import java.time.LocalDate;
import java.util.Objects;


public class Loan {
    private final LoanId id;
    private final BookId bookId;
    private final MemberId memberId;
    private final LocalDate requestDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private LoanStatus status;
    private int extensionCount;
    private final int maxExtensions = 2;

    // Private constructor to enforce factory method usage
    private Loan(LoanId id, BookId bookId, MemberId memberId, LocalDate requestDate) {
        this.id = Objects.requireNonNull(id, "Loan ID cannot be null");
        this.bookId = Objects.requireNonNull(bookId, "Book ID cannot be null");
        this.memberId = Objects.requireNonNull(memberId, "Member ID cannot be null");
        this.requestDate = Objects.requireNonNull(requestDate, "Request date cannot be null");
        this.status = LoanStatus.REQUESTED;
        this.extensionCount = 0;
    }

    // Constructor for reconstruction from persistence
    public Loan(LoanId id, BookId bookId, MemberId memberId, LocalDate requestDate, 
                LocalDate dueDate, LocalDate returnDate, LoanStatus status, int extensionCount) {
        this.id = Objects.requireNonNull(id, "Loan ID cannot be null");
        this.bookId = Objects.requireNonNull(bookId, "Book ID cannot be null");
        this.memberId = Objects.requireNonNull(memberId, "Member ID cannot be null");
        this.requestDate = Objects.requireNonNull(requestDate, "Request date cannot be null");
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.extensionCount = extensionCount;
    }

    /**
     * Factory method to create a new loan request
     */
    public static Loan request(BookId bookId, MemberId memberId) {
        return new Loan(
            LoanId.generate(),
            bookId,
            memberId,
            LocalDate.now()
        );
    }

    /**
     * Approve the loan
     */
    public void approve() {
        if (this.status != LoanStatus.REQUESTED) {
            throw new IllegalStateException("Only requested loans can be approved");
        }
        this.status = LoanStatus.APPROVED;
        this.dueDate = LocalDate.now().plusDays(14); // 2 weeks loan period
    }

    /**
     * Activate the loan (when book is actually given to member)
     */
    public void activate() {
        if (this.status != LoanStatus.APPROVED) {
            throw new IllegalStateException("Only approved loans can be activated");
        }
        this.status = LoanStatus.ACTIVE;
    }

    /**
     * Return the book
     */
    public void returnBook(LocalDate returnDate) {
        if (this.status != LoanStatus.ACTIVE) {
            throw new IllegalStateException("Only active loans can be returned");
        }
        this.returnDate = Objects.requireNonNull(returnDate, "Return date cannot be null");
        this.status = LoanStatus.RETURNED;
    }

    /**
     * Extend the loan period
     */
    public void extend(int days) {
        if (this.status != LoanStatus.ACTIVE) {
            throw new IllegalStateException("Only active loans can be extended");
        }
        if (this.extensionCount >= maxExtensions) {
            throw new IllegalStateException("Maximum number of extensions reached");
        }
        this.dueDate = this.dueDate.plusDays(days);
        this.extensionCount++;
    }

    /**
     * Check if the loan is overdue
     */
    public boolean isOverdue(LocalDate currentDate) {
        return this.status == LoanStatus.ACTIVE && 
               this.dueDate != null && 
               currentDate.isAfter(this.dueDate);
    }

    /**
     * Mark loan as overdue
     */
    public void markAsOverdue() {
        if (this.status == LoanStatus.ACTIVE) {
            this.status = LoanStatus.OVERDUE;
        }
    }

    // Getters
    public LoanId getId() { return id; }
    public BookId getBookId() { return bookId; }
    public MemberId getMemberId() { return memberId; }
    public LocalDate getRequestDate() { return requestDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public LoanStatus getStatus() { return status; }
    public int getExtensionCount() { return extensionCount; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Loan loan = (Loan) o;
        return Objects.equals(id, loan.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", bookId=" + bookId +
                ", memberId=" + memberId +
                ", status=" + status +
                '}';
    }
}

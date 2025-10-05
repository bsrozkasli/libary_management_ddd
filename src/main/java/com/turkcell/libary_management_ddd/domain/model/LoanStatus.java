package com.turkcell.libary_management_ddd.domain.model;


public enum LoanStatus {
    REQUESTED,  // Loan has been requested by member
    APPROVED,   // Loan has been approved by staff
    ACTIVE,     // Book is currently with the member
    RETURNED,   // Book has been returned
    OVERDUE     // Book is overdue
}

package com.turkcell.libary_management_ddd.domain.model;

import java.util.Objects;


public class Member {
    private final MemberId id;
    private String firstName;
    private String lastName;
    private String email;
    private MemberStatus status;

    public Member(MemberId id, String firstName, String lastName, String email) {
        this.id = Objects.requireNonNull(id, "Member ID cannot be null");
        this.firstName = Objects.requireNonNull(firstName, "First name cannot be null");
        this.lastName = Objects.requireNonNull(lastName, "Last name cannot be null");
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.status = MemberStatus.ACTIVE;
    }

    /**
     * Deactivate the member
     */
    public void deactivate() {
        this.status = MemberStatus.INACTIVE;
    }

    /**
     * Activate the member
     */
    public void activate() {
        this.status = MemberStatus.ACTIVE;
    }

    /**
     * Update member information
     */
    public void updateInfo(String firstName, String lastName, String email) {
        this.firstName = Objects.requireNonNull(firstName, "First name cannot be null");
        this.lastName = Objects.requireNonNull(lastName, "Last name cannot be null");
        this.email = Objects.requireNonNull(email, "Email cannot be null");
    }

    /**
     * Check if member is active
     */
    public boolean isActive() {
        return this.status == MemberStatus.ACTIVE;
    }

    // Getters
    public MemberId getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public MemberStatus getStatus() { return status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return Objects.equals(id, member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", status=" + status +
                '}';
    }
}

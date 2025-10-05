package com.turkcell.libary_management_ddd.domain.model;

import java.util.Objects;
import java.util.UUID;


public class MemberId {
    private final String value;

    private MemberId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be null or empty");
        }
        this.value = value;
    }

    public static MemberId of(String value) {
        return new MemberId(value);
    }

    public static MemberId generate() {
        return new MemberId(UUID.randomUUID().toString());
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MemberId memberId = (MemberId) o;
        return Objects.equals(value, memberId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}

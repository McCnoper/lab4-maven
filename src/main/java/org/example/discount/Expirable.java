package org.example.discount;

import java.time.LocalDate;

public interface Expirable {
    LocalDate getValidUntil();

    default boolean isExpired() {
        return LocalDate.now().isAfter(getValidUntil());
    }
}
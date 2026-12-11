package org.example.discount;

import java.time.LocalDate;

public class BlackFridayDiscount extends BaseDiscount implements Expirable {
    private final LocalDate validUntil;

    public BlackFridayDiscount(LocalDate validUntil) {
        super("Чорна п'ятниця 30%");
        this.validUntil = validUntil;
    }

    @Override
    public LocalDate getValidUntil() {
        return validUntil;
    }

    @Override
    protected double computeRawDiscount(double orderAmount) {
        return isExpired() ? 0.0 : orderAmount * 0.30;
    }
}
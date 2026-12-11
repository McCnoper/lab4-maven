package org.example.discount;

import java.time.LocalDate;

public class CouponDiscount extends BaseDiscount implements Expirable {
    private final String code;
    private final double fixedAmount;
    private final LocalDate validUntil;

    public CouponDiscount(String code, double fixedAmount, LocalDate validUntil) {
        super("Купон " + code + " (-" + fixedAmount + " грн)");
        this.code = code;
        this.fixedAmount = fixedAmount;
        this.validUntil = validUntil;
    }

    @Override
    public LocalDate getValidUntil() {
        return validUntil;
    }

    @Override
    protected double computeRawDiscount(double orderAmount) {
        if (isExpired()) {
            return 0.0;
        }
        return fixedAmount;
    }
}
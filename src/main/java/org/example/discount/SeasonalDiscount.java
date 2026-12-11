package org.example.discount;

import java.time.LocalDate;

public class SeasonalDiscount extends BaseDiscount implements Expirable {
    private final double percent;
    private final LocalDate validUntil;

    public SeasonalDiscount(double percent, LocalDate validUntil) {
        super("Сезонна знижка " + percent + "%");
        this.percent = percent;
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
        return orderAmount * (percent / 100.0);
    }
}
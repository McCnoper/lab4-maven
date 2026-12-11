package org.example.discount;

public abstract class BaseDiscount implements DiscountPolicy {
    private final String name;

    protected BaseDiscount(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public final double calculateDiscount(double orderAmount) {
        if (orderAmount <= 0) {
            return 0.0;
        }
        double raw = computeRawDiscount(orderAmount);
        return Math.min(orderAmount, Math.max(0.0, raw));
    }

    protected abstract double computeRawDiscount(double orderAmount);
}
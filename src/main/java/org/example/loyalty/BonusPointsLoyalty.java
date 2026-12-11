package org.example.loyalty;

public class BonusPointsLoyalty implements LoyaltyProgram {
    private final double cashbackPercent;

    public BonusPointsLoyalty(double cashbackPercent) {
        this.cashbackPercent = cashbackPercent;
    }

    @Override
    public String applyLoyalty(double finalPrice) {
        int points = (int) Math.round(finalPrice * (cashbackPercent / 100.0));
        return "Нараховано бонусів: " + points + " балів (" + cashbackPercent + "%)";
    }
}
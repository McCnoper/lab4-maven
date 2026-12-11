package org.example.loyalty;

public class NoLoyalty implements LoyaltyProgram {
    @Override
    public String applyLoyalty(double finalPrice) {
        return "Програма лояльності не активна";
    }
}
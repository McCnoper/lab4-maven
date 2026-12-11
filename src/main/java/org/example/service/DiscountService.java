package org.example.service;

import org.example.discount.DiscountPolicy;
import org.example.discount.Expirable;
import org.example.loyalty.LoyaltyProgram;

public class DiscountService {
    private final DiscountPolicy discountPolicy;
    private final LoyaltyProgram loyaltyProgram;

    public DiscountService(DiscountPolicy discountPolicy, LoyaltyProgram loyaltyProgram) {
        this.discountPolicy = discountPolicy;
        this.loyaltyProgram = loyaltyProgram;
    }

    public void processOrder(double orderAmount) {
        double discount = discountPolicy.calculateDiscount(orderAmount);
        double finalPrice = orderAmount - discount;

        System.out.printf("Замовлення: %.2f грн | %s -> знижка: %.2f грн | До сплати: %.2f грн%n",
                orderAmount, discountPolicy.getName(), discount, finalPrice);

        if (discountPolicy instanceof Expirable expirable) {
            System.out.println("  Строк дії до: " + expirable.getValidUntil()
                    + (expirable.isExpired() ? " (прострочено)" : " (активна)"));
        }

        System.out.println("  Лояльність: " + loyaltyProgram.applyLoyalty(finalPrice));
    }
}
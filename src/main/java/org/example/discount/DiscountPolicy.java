package org.example.discount;

public interface DiscountPolicy {
    String getName();
    double calculateDiscount(double orderAmount);
}
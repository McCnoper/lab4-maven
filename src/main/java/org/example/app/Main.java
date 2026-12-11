package org.example.app;

import org.example.discount.*;
import org.example.loyalty.*;
import org.example.service.DiscountService;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Конфігурація 1: Сезонна знижка + Бонусна програма ===");
        DiscountService service1 = new DiscountService(
                new SeasonalDiscount(15, LocalDate.now().plusDays(10)),
                new BonusPointsLoyalty(5)
        );
        service1.processOrder(1000.0);

        System.out.println("\n=== Конфігурація 2: VIP-знижка (без строку дії) + Без лояльності ===");
        DiscountService service2 = new DiscountService(
                new VipDiscount(20),
                new NoLoyalty()
        );
        service2.processOrder(1000.0);

        System.out.println("\n=== Конфігурація 3: Прострочений купон + Бонусна програма ===");
        DiscountService service3 = new DiscountService(
                new CouponDiscount("SAVE150", 150, LocalDate.now().minusDays(1)),
                new BonusPointsLoyalty(10)
        );
        service3.processOrder(1000.0);

        System.out.println("\n=== Конфігурація 4: Нова реалізація BlackFridayDiscount (DiscountService змінено на 0 рядків) ===");
        DiscountService service4 = new DiscountService(
                new BlackFridayDiscount(LocalDate.now().plusDays(3)),
                new BonusPointsLoyalty(5)
        );
        service4.processOrder(1000.0);
    }
}
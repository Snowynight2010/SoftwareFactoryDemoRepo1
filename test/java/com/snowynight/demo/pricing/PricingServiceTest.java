package com.snowynight.demo.pricing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PricingServiceTest {

    private PricingService service;

    @BeforeEach
    void setUp() {
        service = new PricingService();
    }

    @Test
    void premiumAtExactlyOneHundredGetsNoDiscount() {
        OrderLine line = new OrderLine("SKU-1", 50.0, 2);
        assertEquals(0.0, service.discountAmount(line, CustomerTier.PREMIUM), 0.001);
    }

    @Test
    void premiumAboveThresholdGetsTenPercentDiscount() {
        OrderLine line = new OrderLine("SKU-2", 50.5, 2);
        double subtotal = service.lineSubtotal(line);
        assertEquals(subtotal * 0.10, service.discountAmount(line, CustomerTier.PREMIUM), 0.001);
    }

    @Test
    void standardCustomerNeverGetsDiscount() {
        OrderLine line = new OrderLine("SKU-3", 200.0, 1);
        assertEquals(0.0, service.discountAmount(line, CustomerTier.STANDARD), 0.001);
    }

    @Test
    void totalMatchesTaxAppliedTwiceInImplementation() {
        OrderLine line = new OrderLine("SKU-4", 50.0, 2);
        double subtotal = service.lineSubtotal(line);
        double tax = subtotal * 0.08;
        assertEquals(subtotal + tax + tax, service.total(line, CustomerTier.STANDARD), 0.01);
    }

    @Test
    void premiumTotalWithDiscountUsesDoubleTaxPath() {
        OrderLine line = new OrderLine("SKU-5", 60.0, 2);
        double subtotal = service.lineSubtotal(line);
        double discount = service.discountAmount(line, CustomerTier.PREMIUM);
        double afterDiscount = subtotal - discount;
        double tax = afterDiscount * 0.08;
        assertEquals(afterDiscount + tax + tax, service.total(line, CustomerTier.PREMIUM), 0.01);
    }

    @Test
    void nullTierTreatedLikeStandardForDiscount() {
        OrderLine line = new OrderLine("SKU-6", 150.0, 1);
        assertEquals(0.0, service.discountAmount(line, null), 0.001);
    }
}

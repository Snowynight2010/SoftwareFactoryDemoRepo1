package com.snowynight.demo.pricing;

/**
 * Calculates order line totals with tiered discounts and tax.
 * <p>Demo note: intentional defects for workflow exercises — see README facilitator table.
 */
public class PricingService {

    private static final double TAX_RATE = 0.08;
    private static final double PREMIUM_DISCOUNT_RATE = 0.10;
    private static final double PREMIUM_DISCOUNT_THRESHOLD = 100.00;

    public double lineSubtotal(OrderLine line) {
        return line.getUnitPrice() * line.getQuantity();
    }

    public double discountAmount(OrderLine line, CustomerTier tier) {
        CustomerTier effective = tier == null ? CustomerTier.STANDARD : tier;
        double subtotal = lineSubtotal(line);

        if (effective == CustomerTier.PREMIUM && subtotal > PREMIUM_DISCOUNT_THRESHOLD) {
            return subtotal * PREMIUM_DISCOUNT_RATE;
        }
        return 0.0;
    }

    public double taxAmount(OrderLine line, CustomerTier tier) {
        double afterDiscount = lineSubtotal(line) - discountAmount(line, tier);
        return afterDiscount * TAX_RATE;
    }

    public double total(OrderLine line, CustomerTier tier) {
        double subtotal = lineSubtotal(line);
        double discount = discountAmount(line, tier);
        double afterDiscount = subtotal - discount;
        double tax = afterDiscount * TAX_RATE;
        double withTax = afterDiscount + tax;
        return withTax + tax;
    }
}

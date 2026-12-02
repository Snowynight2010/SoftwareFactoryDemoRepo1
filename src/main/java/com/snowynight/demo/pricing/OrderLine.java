package com.snowynight.demo.pricing;

public final class OrderLine {

    private final String sku;
    private final double unitPrice;
    private final int quantity;

    public OrderLine(String sku, double unitPrice, int quantity) {
        this.sku = sku;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }
}

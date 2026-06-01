package com.fp.code.ubConferenceCenter;

import java.util.ArrayList;
import java.util.List;

public class RentalOrder {
    public record Totals(int subtotal, int tax) {
    }

    private String customerName;
    private int subtotal = 0;
    private int tax = 0;
    private RentalReceipt receipt = new RentalReceipt();
    private List<Bonus> bonuses = new ArrayList<>();

    public RentalOrder(String customerName) {
        this.customerName = customerName;
    }

    public void addBonus(Bonus bonus) {
        bonuses.add(bonus);
    }

    public void rent(CatalogItem item, int days) {
        int unitPrice = item.getUnitPrice();
        int price = item.getDiscountedPrice(days);
        int thisTax = (int) Math.round(price * item.getTaxRate());
        receipt.add(new RentalItem(item.getName(), days,
                unitPrice, price, thisTax));
        subtotal += price;
        tax += thisTax;
    }

    public RentalItem[] getReceipt() {
        return receipt.buildReceipt(bonuses);
    }

    public String getCustomerName() {
        return customerName;
    }

    public Totals getTotals() {
        return new Totals(subtotal, tax);
    }
}
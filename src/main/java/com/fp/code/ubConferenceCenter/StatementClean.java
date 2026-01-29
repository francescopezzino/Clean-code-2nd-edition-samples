package com.fp.code.ubConferenceCenter;

import java.util.ArrayList;
import java.util.List;

/**
 * This is an example of the Single Responsibility Principle (SRP)4 in action. The stakeholders of our system
 * who are most concerned about taxation will most probably be the only ones asking for changes to the getTax function,
 * whereas the stakeholders who are interested in discounts will most likely be the only ones affecting
 * the calculatePrice and isEligibleForDiscount functions.
 */
public class StatementClean {

    private ItemList items = new ItemList();

    public record Totals(int subtotal, int tax) {
    }

    private String customerName;
    private int subtotal = 0;
    private int tax = 0;

    public StatementClean(String customerName) {
        this.customerName = customerName;
    }

    public void rent(CatalogItem item, int days) {
        int unitPrice = item.getUnitPrice();
        int price = calculatePrice(item, days, unitPrice);
        int thisTax = (int) Math.round(price * item.getTaxRate());
        items.add(item, days, unitPrice, price, thisTax);
        subtotal += price;
        tax += thisTax;
    }

    private int calculatePrice(CatalogItem item, int days, int unitPrice) {
        boolean eligibleForDiscount = item.isEligibleForDiscount(days);
        int price = unitPrice * days;
        if (eligibleForDiscount) price = (int) Math.round(price * .9);
        return price;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Totals getTotals() {
        return new Totals(subtotal, tax);
    }
}
package com.fp.code.ubConferenceCenter;

/**
 * This is an example of the Single Responsibility Principle (SRP) in action. The stakeholders of our system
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
        int price = item.getDiscountedPrice(days);
        int thisTax = (int) Math.round(price * item.getTaxRate());
        items.add(item, days, unitPrice, price, thisTax);
        subtotal += price;
        tax += thisTax;
    }

    public RentalItem[] getItems() {
        return items.getItems();
    }

    public String getCustomerName() {
        return customerName;
    }

    public Totals getTotals() {
        return new Totals(subtotal, tax);
    }
}

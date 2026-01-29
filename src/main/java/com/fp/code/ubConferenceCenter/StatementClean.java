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
    public enum CatalogItem {SMALL_ROOM, LARGE_ROOM,
        PROJECTOR, COFFEE, COOKIES}

    public record RentalItem(CatalogItem type,
                             int days,
                             int unitPrice,
                             int price,
                             int tax) {
    }

    public record Totals(int subtotal, int tax) {
    }

    private String customerName;
    private int subtotal = 0;
    private int tax = 0;
    private List<RentalItem> items = new ArrayList<>();

    public StatementClean(String customerName) {
        this.customerName = customerName;
    }

    public void rent(CatalogItem item, int days) {
        int unitPrice = getUnitPrice(item);
        int price = calculatePrice(item, days, unitPrice);
        int thisTax = getTax(item, price);
        items.add(new RentalItem(item, days, unitPrice, price, thisTax));
        subtotal += price;
        tax += thisTax;
    }

    private int getUnitPrice(CatalogItem item) {
        return switch (item) {
            case SMALL_ROOM -> 100;
            case LARGE_ROOM -> 150;
            case PROJECTOR -> 50;
            case COFFEE -> 10;
            case COOKIES -> 15;
        };
    }

    private int getTax(CatalogItem item, int price) {
        return switch (item) {
            case SMALL_ROOM, LARGE_ROOM, PROJECTOR ->
                    (int) Math.round(price * .05);
            case COFFEE,COOKIES -> 0;
        };
    }

    private int calculatePrice(CatalogItem item, int days, int unitPrice) {
        boolean eligibleForDiscount = isEligibleForDiscount(item, days);
        int price = unitPrice * days;
        if (eligibleForDiscount) price = (int) Math.round(price * .9);
        return price;
    }
    private boolean isEligibleForDiscount(CatalogItem item, int days) {
        return switch (item) {
            case SMALL_ROOM, LARGE_ROOM -> days == 5;
            case PROJECTOR, COFFEE, COOKIES-> false;
        };
    }


//    public void rent(CatalogItem item, int days) {
//        int unitPrice = switch (item) {
//            case SMALL_ROOM -> 100;
//            case LARGE_ROOM -> 150;
//            case PROJECTOR -> 50;
//            case COFFEE -> 10;
//            case COOKIES -> 15;
//        };
//
//        boolean eligibleForDiscount = switch (item) {
//            case SMALL_ROOM, LARGE_ROOM -> days == 5;
//            case PROJECTOR, COFFEE, COOKIES-> false;
//        };
//
//        int price = unitPrice * days;
//
//        if (eligibleForDiscount) price = (int) Math.round(price * .9);
//
//        subtotal += price;
//        int thisTax = switch (item) {
//            case SMALL_ROOM, LARGE_ROOM, PROJECTOR ->
//                    (int) Math.round(price * .05);
//            case COFFEE,COOKIES -> 0;
//        };
//        tax += thisTax;
//        items.add(new RentalItem(item, days, unitPrice, price, thisTax));
//    }

    public RentalItem[] getItems() {
        List<RentalItem> items = new ArrayList<>(this.items);
        boolean largeRoomFiveDays = items.stream().anyMatch(
                item -> item.type() == CatalogItem.LARGE_ROOM && item.days() == 5);
        boolean coffeeFiveDays = items.stream().anyMatch(
                item -> item.type() == CatalogItem.COFFEE && item.days() == 5);
        if (largeRoomFiveDays && coffeeFiveDays)
            items.add(new RentalItem(CatalogItem.COOKIES, 5, 0, 0, 0));
        return items.toArray(new RentalItem[0]);
    }

    public String getCustomerName() {
        return customerName;
    }

    public Totals getTotals() {
        return new Totals(subtotal, tax);
    }
}
package com.fp.code.ubConferenceCenter;

/**
 * Represents a rentable item in the conference center catalog.
 * Each implementation encapsulates its own pricing, tax, and discount rules,
 * allowing new item types to be added without modifying existing code (OCP).
 */
public interface CatalogItem {

    boolean isEligibleForDiscount(int days);
    int getUnitPrice();
    double getTaxRate();
    String getName();
    int getDiscountedPrice(int days);
}

package com.fp.code.ubConferenceCenter;

/**
 * Now when we add NotePads, we’ll only have to change the enum, and, perhaps, the getItems function. However,
 * the OCP tells us to keep new changes out of old modules. So it would be better,
 * from an OCP point of view, to get that enum out of the Statement module altogether
 * so that when we add NotePads, we can leave the Statement module untouched.
 */
public interface CatalogItem {

    boolean isEligibleForDiscount(int days);
    int getUnitPrice();
    double getTaxRate();
    String getName();
    int getDiscountedPrice(int days);
}
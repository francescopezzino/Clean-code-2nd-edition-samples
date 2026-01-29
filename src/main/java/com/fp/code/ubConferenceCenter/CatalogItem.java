package com.fp.code.ubConferenceCenter;

/**
 * Now when we add NotePads, we’ll only have to change the enum, and, perhaps, the getItems function. However,
 * the OCP tells us to keep new changes out of old modules. So it would be better,
 * from an OCP point of view, to get that enum out of the Statement module altogether
 * so that when we add NotePads, we can leave the Statement module untouched.
 */
public enum CatalogItem {
    SMALL_ROOM(100, .05),
    LARGE_ROOM(150, .05),
    PROJECTOR(50, .05),
    COFFEE(10, 0),
    COOKIES(15, 0);

    double taxRate;
    int unitPrice;

    CatalogItem(int unitPrice, double taxRate) {
        this.unitPrice = unitPrice;
        this.taxRate = taxRate;
    }
}
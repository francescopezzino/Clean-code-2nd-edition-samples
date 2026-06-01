package com.fp.code.ubConferenceCenter.catalogitems;

import com.fp.code.ubConferenceCenter.CatalogItem;

public class SmallRoom implements CatalogItem {
    @Override
    public boolean isEligibleForDiscount(int days) {
        return days == 5;
    }

    @Override
    public int getDiscountedPrice(int days) {
        double discountRate = (days == 5) ? 0.9 : 1.0;
        return (int) Math.round(getUnitPrice() * days * discountRate);
    }

    @Override
    public int getUnitPrice() {
        return 100;
    }

    @Override
    public double getTaxRate() {
        return .05;
    }

    @Override
    public String getName() {
        return "SMALL_ROOM";
    }
}

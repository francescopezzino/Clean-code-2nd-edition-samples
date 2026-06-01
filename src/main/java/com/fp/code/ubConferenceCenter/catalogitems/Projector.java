package com.fp.code.ubConferenceCenter.catalogitems;

import com.fp.code.ubConferenceCenter.CatalogItem;

public class Projector implements CatalogItem {
    @Override
    public boolean isEligibleForDiscount(int days) {
        return false;
    }

    @Override
    public int getDiscountedPrice(int days) {
        return getUnitPrice() * days;
    }

    @Override
    public int getUnitPrice() {
        return 50;
    }

    @Override
    public double getTaxRate() {
        return .05;
    }

    @Override
    public String getName() {
        return "PROJECTOR";
    }
}

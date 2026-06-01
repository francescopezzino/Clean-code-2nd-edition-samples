package com.fp.code.ubConferenceCenter.catalogitems;

import com.fp.code.ubConferenceCenter.CatalogItem;

public class Cookies implements CatalogItem {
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
        return 15;
    }

    @Override
    public double getTaxRate() {
        return 0;
    }

    @Override
    public String getName() {
        return "COOKIES";
    }
}

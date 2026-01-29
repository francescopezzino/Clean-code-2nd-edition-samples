package com.fp.code.ubConferenceCenter;

import java.util.ArrayList;
import java.util.List;

public class ItemList {
    private List<RentalItem> items = new ArrayList<>();

    public void add(CatalogItem item, int days, int unitPrice,
                    int price, int thisTax) {
        items.add(new RentalItem(item, days, unitPrice, price, thisTax));
    }

    public RentalItem[] getItems() {
        boolean largeRoomFiveDays = items.stream().anyMatch(
                item -> item.type() == CatalogItem.LARGE_ROOM && item.days() == 5);
        boolean coffeeFiveDays = items.stream().anyMatch(
                item -> item.type() == CatalogItem.COFFEE && item.days() == 5);
        if (largeRoomFiveDays && coffeeFiveDays)
            items.add(new RentalItem(CatalogItem.COOKIES, 5, 0, 0, 0));
        return items.toArray(new RentalItem[0]);
    }
}
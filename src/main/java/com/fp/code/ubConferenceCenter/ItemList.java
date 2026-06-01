package com.fp.code.ubConferenceCenter;

import java.util.ArrayList;
import java.util.List;

public class ItemList {
    private List<RentalItem> items = new ArrayList<>();

    public void add(CatalogItem item, int days, int unitPrice,
                    int price, int thisTax) {
        items.add(new RentalItem(item.getName(), days, unitPrice, price, thisTax));
    }

    public RentalItem[] getItems() {
        List<RentalItem> result = new ArrayList<>(this.items);
        boolean largeRoomFiveDays = result.stream().anyMatch(
                item -> item.type().equals("LARGE_ROOM") && item.days() == 5);
        boolean coffeeFiveDays = result.stream().anyMatch(
                item -> item.type().equals("COFFEE") && item.days() == 5);
        if (largeRoomFiveDays && coffeeFiveDays)
            result.add(new RentalItem("COOKIES", 5, 0, 0, 0));
        return result.toArray(new RentalItem[0]);
    }
}

package com.fp.code.ubConferenceCenter;

import java.util.ArrayList;
import java.util.List;

public class RentalReceipt {
    private List<RentalItem> items = new ArrayList<>();

    public void add(RentalItem item) {
        items.add(item);
    }

    public RentalItem[] buildReceipt(List<Bonus> bonuses) {
        List<RentalItem> finalItems = new ArrayList<>(this.items);
        finalItems.addAll(addBonuses(bonuses));
        return finalItems.toArray(new RentalItem[0]);
    }

    private List<RentalItem> addBonuses(List<Bonus> bonuses) {
        List<RentalItem> bonusItems = new ArrayList<>();
        for (Bonus bonus : bonuses)
            bonus.checkAndAdd(items, bonusItems);
        return bonusItems;
    }
}

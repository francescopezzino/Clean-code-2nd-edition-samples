package com.fp.code.ubConferenceCenter.bonuses;

import com.fp.code.ubConferenceCenter.Bonus;
import com.fp.code.ubConferenceCenter.RentalItem;

import java.util.List;

public class CookieBonus implements Bonus {

    @Override
    public void checkAndAdd(List<RentalItem> items, List<RentalItem> bonusItems) {
        boolean largeRoomFiveDays = items.stream().anyMatch(
                item -> item.type().equals("LARGE_ROOM") && item.days() == 5);
        boolean coffeeFiveDays = items.stream().anyMatch(
                item -> item.type().equals("COFFEE") && item.days() == 5);
        if (largeRoomFiveDays && coffeeFiveDays)
            bonusItems.add(new RentalItem("COOKIES", 5, 0, 0, 0));
    }
}

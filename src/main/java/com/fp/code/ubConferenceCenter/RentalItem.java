package com.fp.code.ubConferenceCenter;

public record RentalItem(CatalogItem type,
                         int days,
                         int unitPrice,
                         int price,
                         int tax) {
}
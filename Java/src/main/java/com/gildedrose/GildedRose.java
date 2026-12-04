package com.gildedrose;

class GildedRose {
    Item[] items;

    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;
    private static final int QUALITY_CHANGE = 1;
    private static final int CONJURED_QUALITY_CHANGE = 2;
    private static final int SELL_IN_CHANGE = 1;
    private static final int BACKSTAGE_PASS_FIRST_THRESHOLD = 11;
    private static final int BACKSTAGE_PASS_SECOND_THRESHOLD = 6;
    private static final int EXPIRATION_THRESHOLD = 0;
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured Mana Cake";

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            int qualityChange = items[i].name.equals(CONJURED)
                    ? CONJURED_QUALITY_CHANGE
                    : QUALITY_CHANGE;

            if (!items[i].name.equals(AGED_BRIE)
                    && !items[i].name.equals(BACKSTAGE_PASS)) {
                if (items[i].quality > MIN_QUALITY) {
                    if (!items[i].name.equals(SULFURAS)) {
                        items[i].quality = Math.max(MIN_QUALITY, items[i].quality - qualityChange);
                    }
                }
            } else {
                if (items[i].quality < MAX_QUALITY) {
                    items[i].quality = items[i].quality + QUALITY_CHANGE;

                    if (items[i].name.equals(BACKSTAGE_PASS)) {
                        if (items[i].sellIn < BACKSTAGE_PASS_FIRST_THRESHOLD) {
                            if (items[i].quality < MAX_QUALITY) {
                                items[i].quality = items[i].quality + QUALITY_CHANGE;
                            }
                        }

                        if (items[i].sellIn < BACKSTAGE_PASS_SECOND_THRESHOLD) {
                            if (items[i].quality < MAX_QUALITY) {
                                items[i].quality = items[i].quality + QUALITY_CHANGE;
                            }
                        }
                    }
                }
            }

            if (!items[i].name.equals(SULFURAS)) {
                items[i].sellIn = items[i].sellIn - SELL_IN_CHANGE;
            }

            if (items[i].sellIn < EXPIRATION_THRESHOLD) {
                if (!items[i].name.equals(AGED_BRIE)) {
                    if (!items[i].name.equals(BACKSTAGE_PASS)) {
                        if (items[i].quality > MIN_QUALITY) {
                            if (!items[i].name.equals(SULFURAS)) {
                                items[i].quality = Math.max(MIN_QUALITY, items[i].quality - qualityChange);
                            }
                        }
                    } else {
                        items[i].quality = MIN_QUALITY;
                    }
                } else {
                    if (items[i].quality < MAX_QUALITY) {
                        items[i].quality = items[i].quality + QUALITY_CHANGE;
                    }
                }
            }
        }
    }
}

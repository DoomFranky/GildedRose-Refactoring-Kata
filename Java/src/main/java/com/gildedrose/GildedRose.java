package com.gildedrose;

class GildedRose {
    Item[] items;

    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;
    private static final int QUALITY_CHANGE = 1;
    private static final int CONJURED_QUALITY_CHANGE = 2;
    private static final int SELL_IN_CHANGE = 1;
    private static final int EXPIRATION_QUALITY_MULTIPLIER = 2;
    private static final int BACKSTAGE_PASS_FIRST_THRESHOLD = 10;
    private static final int BACKSTAGE_PASS_SECOND_THRESHOLD = 5;
    private static final int BACKSTAGE_PASS_LOW_QUALITY_CHANGE = 2;
    private static final int BACKSTAGE_PASS_HIGH_QUALITY_CHANGE = 3;
    private static final int EXPIRATION_THRESHOLD = 0;
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured Mana Cake";

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateItem(item);
        }
    }

    public void updateItem(Item item) {
        if (item.name.equals(SULFURAS)) {
            return;
        }

        decreaseSellIn(item);
        updateItemQuality(item);
        keepQualityWithinBounds(item);
    }

    public void decreaseSellIn(Item item) {
        item.sellIn -= SELL_IN_CHANGE;
    }

    public void updateItemQuality(Item item) {
        if (item.name.equals(AGED_BRIE)) {
            updateAgedBrieQuality(item);
        } else if (item.name.equals(BACKSTAGE_PASS)) {
            updateBackstagePassQuality(item);
        } else if (item.name.equals(CONJURED)) {
            updateConjuredQuality(item);
        } else {
            updateRegularItemQuality(item);
        }
    }

    public void updateAgedBrieQuality(Item item) {
        if (item.sellIn >= EXPIRATION_THRESHOLD) {
            increaseQuality(item, QUALITY_CHANGE);
        } else {
            increaseQualityAfterExpiration(item, QUALITY_CHANGE);
        }
    }

    private void updateBackstagePassQuality(Item item) {
        if (item.sellIn >= EXPIRATION_THRESHOLD) {
            if (item.sellIn < BACKSTAGE_PASS_SECOND_THRESHOLD) {
                increaseQuality(item, BACKSTAGE_PASS_HIGH_QUALITY_CHANGE);
            } else if (item.sellIn < BACKSTAGE_PASS_FIRST_THRESHOLD) {
                increaseQuality(item, BACKSTAGE_PASS_LOW_QUALITY_CHANGE);
            } else {
                increaseQuality(item, QUALITY_CHANGE);
            }
        } else {
            setQualityToMinimum(item);
        }
    }

    public void updateConjuredQuality(Item item) {
        if (item.sellIn >= EXPIRATION_THRESHOLD) {
            decreaseQuality(item, CONJURED_QUALITY_CHANGE);
        } else {
            decreaseQualityAfterExpiration(item, CONJURED_QUALITY_CHANGE);
        }
    }

    public void updateRegularItemQuality(Item item) {
        if (item.sellIn >= EXPIRATION_THRESHOLD) {
            decreaseQuality(item, QUALITY_CHANGE);
        } else {
            decreaseQualityAfterExpiration(item, QUALITY_CHANGE);
        }
    }

    public void increaseQuality(Item item, int amount) {
        item.quality += amount;
    }

    public void increaseQualityAfterExpiration(Item item, int amount) {
        increaseQuality(item, amount * EXPIRATION_QUALITY_MULTIPLIER);
    }

    public void decreaseQuality(Item item, int amount) {
        item.quality -= amount;
    }

    public void decreaseQualityAfterExpiration(Item item, int amount) {
        decreaseQuality(item, amount * EXPIRATION_QUALITY_MULTIPLIER);
    }

    public void setQualityToMinimum(Item item) {
        item.quality = MIN_QUALITY;
    }

    public void keepQualityWithinBounds(Item item) {
        if (item.quality > MAX_QUALITY) {
            setQualityToMaximum(item);
        }

        if (item.quality < MIN_QUALITY) {
            setQualityToMinimum(item);
        }
    }

    public void setQualityToMaximum(Item item) {
        item.quality = MAX_QUALITY;
    }
}

package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void sell_in_should_pass_for_random_item() {
        Item[] items = new Item[] { 
            new Item("Test Item", 10, 1),
            new Item("Test Item", -2, 0),
            new Item("Test Item", 0, 0),
         };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(9, app.items[0].sellIn);
        assertEquals(-3, app.items[1].sellIn);
        assertEquals(-1, app.items[2].sellIn);
    }

    @Test
    void sell_in_should_not_be_reduce_for_legendary_item(){
        Item[] items = new Item[] {
            new Item("Sulfuras, Hand of Ragnaros",10,1),
            new Item("Sulfuras, Hand of Ragnaros",-2,0),
            new Item("Sulfuras, Hand of Ragnaros",0,0),
        };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(10,app.items[0].sellIn);
        assertEquals(-2,app.items[1].sellIn);
        assertEquals(0,app.items[2].sellIn);
    }

    @Test
    void quality_should_not_be_negative_for_random_item() {
        Item[] items = { new Item("Test Item", 10, 0) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(0, app.items[0].quality);
    }

    @Test
    void a_normal_item_loses_one_quality_point_per_day() {
        Item[] items = { new Item("+5 Dexterity Vest", 10, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(19, app.items[0].quality);
    }

    @Test
    void a_normal_item_loses_two_quality_points_per_day_after_sell_in_date() {
        Item[] items = { new Item("+5 Dexterity Vest", 0, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(18, app.items[0].quality);
    }

    @Test 
    void a_normal_item_quality_should_not_be_negative() {
        Item[] items = { new Item("+5 Dexterity Vest", 0, 1) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(0, app.items[0].quality);
    }

    @Test 
    void a_normal_item_quality_should_not_be_above_50() {
        Item[] items = { new Item("Test", 10, 60) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void a_conjured_item_loses_two_quality_points_per_day() {
        Item[] items = { new Item("Conjured Mana Cake", 10, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(18, app.items[0].quality);
    }

    @Test
    void a_conjured_item_loses_four_quality_points_per_day_after_sell_in_date() {
        Item[] items = { new Item("Conjured Mana Cake", 0, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(16, app.items[0].quality);
    }

    @Test
    void a_conjured_item_quality_should_not_be_negative() {
        Item[] items = { new Item("Conjured Mana Cake", 0, 3) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(0, app.items[0].quality);
    }
   
    @Test 
    void aged_brie_quality_should_increase_by_one_per_day() {
        Item[] items = { 
            new Item("Aged Brie", 10, 10),
            new Item("Aged Brie", 5, 20),
            new Item("Aged Brie", 2, 30),};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(11, app.items[0].quality);
        assertEquals(4, app.items[1].sellIn);
        assertEquals(21, app.items[1].quality);
        assertEquals(1, app.items[2].sellIn);
        assertEquals(31, app.items[2].quality);
    }
    @Test 
    void aged_brie_quality_should_increase_by_two_per_day_after_sell_in_date() {
        Item[] items = { 
            new Item("Aged Brie", 0, 10),
            new Item("Aged Brie", -1, 20),
            new Item("Aged Brie", -2, 30),};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(12, app.items[0].quality);
        assertEquals(-2, app.items[1].sellIn);
        assertEquals(22, app.items[1].quality);
        assertEquals(-3, app.items[2].sellIn);
        assertEquals(32, app.items[2].quality);
    }

    @Test
    void aged_brie_quality_should_not_be_above_50() {
        Item[] items = { 
            new Item("Aged Brie", 10, 50),
            new Item("Aged Brie", 0, 49),
            new Item("Aged Brie", -1, 48),};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(50, app.items[0].quality);
        assertEquals(-1, app.items[1].sellIn);
        assertEquals(50, app.items[1].quality);
        assertEquals(-2, app.items[2].sellIn);
        assertEquals(50, app.items[2].quality);
    }

    @Test 
    void backstage_passes_quality_should_increase_by_one_per_day_when_sell_in_is_greater_than_10() {
        Item[] items = { 
            new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
            new Item("Backstage passes to a TAFKAL80ETC concert", 11, 30),};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(14, app.items[0].sellIn);
        assertEquals(21, app.items[0].quality);
        assertEquals(10, app.items[1].sellIn);
        assertEquals(31, app.items[1].quality);
    }

    @Test 
    void backstage_passes_quality_should_increase_by_two_per_day_when_sell_in_is_between_6_and_10() {
        Item[] items = { 
            new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20),
            new Item("Backstage passes to a TAFKAL80ETC concert", 6, 30),};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(22, app.items[0].quality);
        assertEquals(5, app.items[1].sellIn);
        assertEquals(32, app.items[1].quality);
    }

    @Test 
    void backstage_passes_quality_should_increase_by_three_per_day_when_sell_in_is_between_1_and_5() {
        Item[] items = { 
            new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20),
            new Item("Backstage passes to a TAFKAL80ETC concert", 1, 30),};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(4, app.items[0].sellIn);
        assertEquals(23, app.items[0].quality);
        assertEquals(0, app.items[1].sellIn);
        assertEquals(33, app.items[1].quality);
    }

    @Test 
    void backstage_passes_quality_should_drop_to_zero_after_sell_in_date() {
        Item[] items = { 
            new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20),
            new Item("Backstage passes to a TAFKAL80ETC concert", -1, 30),};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(0, app.items[0].quality);
        assertEquals(-2, app.items[1].sellIn);
        assertEquals(0, app.items[1].quality);
    }
}
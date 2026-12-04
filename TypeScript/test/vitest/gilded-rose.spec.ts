import { Item, GildedRose } from '@/gilded-rose';

describe('Gilded Rose', () => {
  it('decreases a normal item quality by one before sell-in', () => {
    const item = new Item('+5 Dexterity Vest', 10, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(9);
    expect(item.quality).toBe(19);
  });

  it('decreases a normal item quality by two after sell-in', () => {
    const item = new Item('+5 Dexterity Vest', 0, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(-1);
    expect(item.quality).toBe(18);
  });

  it('does not decrease a normal item quality below zero', () => {
    const item = new Item('+5 Dexterity Vest', 0, 1);
    new GildedRose([item]).updateQuality();

    expect(item.quality).toBe(0);
  });

  it('caps regular item quality at fifty', () => {
    const item = new Item('+5 Dexterity Vest', 10, 60);
    new GildedRose([item]).updateQuality();

    expect(item.quality).toBe(50);
  });

  it('decreases a conjured item quality by two before sell-in', () => {
    const item = new Item('Conjured Mana Cake', 10, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(9);
    expect(item.quality).toBe(18);
  });

  it('decreases a conjured item quality by four after sell-in', () => {
    const item = new Item('Conjured Mana Cake', 0, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(-1);
    expect(item.quality).toBe(16);
  });

  it('does not decrease a conjured item quality below zero', () => {
    const item = new Item('Conjured Mana Cake', 0, 3);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(-1);
    expect(item.quality).toBe(0);
  });

  it('increases Aged Brie quality by one before sell-in', () => {
    const item = new Item('Aged Brie', 10, 10);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(9);
    expect(item.quality).toBe(11);
  });

  it('increases Aged Brie quality by two after sell-in', () => {
    const item = new Item('Aged Brie', 0, 10);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(-1);
    expect(item.quality).toBe(12);
  });

  it('does not increase Aged Brie quality above fifty', () => {
    const item = new Item('Aged Brie', 10, 50);
    new GildedRose([item]).updateQuality();

    expect(item.quality).toBe(50);
  });

  it('increases a backstage pass quality by one when sell-in is above ten', () => {
    const item = new Item('Backstage passes to a TAFKAL80ETC concert', 11, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(10);
    expect(item.quality).toBe(21);
  });

  it('increases a backstage pass quality by two when sell-in is ten', () => {
    const item = new Item('Backstage passes to a TAFKAL80ETC concert', 10, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(9);
    expect(item.quality).toBe(22);
  });

  it('increases a backstage pass quality by three when sell-in is five', () => {
    const item = new Item('Backstage passes to a TAFKAL80ETC concert', 5, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(4);
    expect(item.quality).toBe(23);
  });

  it('drops a backstage pass quality to zero after sell-in', () => {
    const item = new Item('Backstage passes to a TAFKAL80ETC concert', 0, 20);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(-1);
    expect(item.quality).toBe(0);
  });

  it('does not change Sulfuras', () => {
    const item = new Item('Sulfuras, Hand of Ragnaros', 10, 80);
    new GildedRose([item]).updateQuality();

    expect(item.sellIn).toBe(10);
    expect(item.quality).toBe(80);
  });

  it('uses the normal quality change with one day remaining', () => {
    const normalItem = new Item('+5 Dexterity Vest', 1, 20);
    const conjuredItem = new Item('Conjured Mana Cake', 1, 20);
    const agedBrie = new Item('Aged Brie', 1, 10);
    new GildedRose([normalItem, conjuredItem, agedBrie]).updateQuality();

    expect(normalItem.sellIn).toBe(0);
    expect(normalItem.quality).toBe(19);
    expect(conjuredItem.sellIn).toBe(0);
    expect(conjuredItem.quality).toBe(18);
    expect(agedBrie.sellIn).toBe(0);
    expect(agedBrie.quality).toBe(11);
  });
});

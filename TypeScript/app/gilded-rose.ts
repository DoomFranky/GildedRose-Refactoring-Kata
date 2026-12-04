export class Item {
  name: string;
  sellIn: number;
  quality: number;

  constructor(name, sellIn, quality) {
    this.name = name;
    this.sellIn = sellIn;
    this.quality = quality;
  }
}

export class GildedRose {
  private static readonly MAX_QUALITY = 50;
  private static readonly MIN_QUALITY = 0;
  private static readonly QUALITY_CHANGE = 1;
  private static readonly CONJURED_QUALITY_CHANGE = 2;
  private static readonly SELL_IN_CHANGE = 1;
  private static readonly EXPIRATION_QUALITY_MULTIPLIER = 2;
  private static readonly BACKSTAGE_PASS_LOW_QUALITY_INCREASE_THRESHOLD = 10;
  private static readonly BACKSTAGE_PASS_LOW_QUALITY_INCREASE = 2;
  private static readonly BACKSTAGE_PASS_HIGH_QUALITY_INCREASE_THRESHOLD = 5;
  private static readonly BACKSTAGE_PASS_HIGH_QUALITY_INCREASE = 3;
  private static readonly EXPIRATION_THRESHOLD = 0;
  private static readonly AGED_BRIE = 'Aged Brie';
  private static readonly BACKSTAGE_PASS = 'Backstage passes to a TAFKAL80ETC concert';
  private static readonly SULFURAS = 'Sulfuras, Hand of Ragnaros';
  private static readonly CONJURED = 'Conjured Mana Cake';

  items: Array<Item>;

  constructor(items = [] as Array<Item>) {
    this.items = items;
  }

  public updateQuality(): Array<Item> {
    for (const item of this.items) {
      this.updateItem(item);
    }

    return this.items;
  }

  public updateItem(item: Item): void {
    if (item.name === GildedRose.SULFURAS) {
      return;
    }

    this.decreaseSellIn(item);
    this.updateItemQuality(item);
    this.keepQualityWithinBounds(item);
  }

  public decreaseSellIn(item: Item): void {
    item.sellIn -= GildedRose.SELL_IN_CHANGE;
  }

  public updateItemQuality(item: Item): void {
    if (item.name === GildedRose.AGED_BRIE) {
      this.updateAgedBrieQuality(item);
    } else if (item.name === GildedRose.BACKSTAGE_PASS) {
      this.updateBackstagePassQuality(item);
    } else if (item.name === GildedRose.CONJURED) {
      this.updateConjuredQuality(item);
    } else {
      this.updateRegularItemQuality(item);
    }
  }

  public updateAgedBrieQuality(item: Item): void {
    if (item.sellIn >= GildedRose.EXPIRATION_THRESHOLD) {
      this.increaseQuality(item, GildedRose.QUALITY_CHANGE);
    } else {
      this.increaseQualityAfterExpiration(item, GildedRose.QUALITY_CHANGE);
    }
  }

  private updateBackstagePassQuality(item: Item): void {
    if (item.sellIn >= GildedRose.EXPIRATION_THRESHOLD) {
      if (item.sellIn < GildedRose.BACKSTAGE_PASS_HIGH_QUALITY_INCREASE_THRESHOLD) {
        this.increaseQuality(item, GildedRose.BACKSTAGE_PASS_HIGH_QUALITY_INCREASE);
      } else if (item.sellIn < GildedRose.BACKSTAGE_PASS_LOW_QUALITY_INCREASE_THRESHOLD) {
        this.increaseQuality(item, GildedRose.BACKSTAGE_PASS_LOW_QUALITY_INCREASE);
      } else {
        this.increaseQuality(item, GildedRose.QUALITY_CHANGE);
      }
    } else {
      this.setQualityToMinimum(item);
    }
  }

  public updateConjuredQuality(item: Item): void {
    if (item.sellIn >= GildedRose.EXPIRATION_THRESHOLD) {
      this.decreaseQuality(item, GildedRose.CONJURED_QUALITY_CHANGE);
    } else {
      this.decreaseQualityAfterExpiration(item, GildedRose.CONJURED_QUALITY_CHANGE);
    }
  }

  public updateRegularItemQuality(item: Item): void {
    if (item.sellIn >= GildedRose.EXPIRATION_THRESHOLD) {
      this.decreaseQuality(item, GildedRose.QUALITY_CHANGE);
    } else {
      this.decreaseQualityAfterExpiration(item, GildedRose.QUALITY_CHANGE);
    }
  }

  public increaseQuality(item: Item, amount: number): void {
    item.quality += amount;
  }

  public increaseQualityAfterExpiration(item: Item, amount: number): void {
    this.increaseQuality(item, amount * GildedRose.EXPIRATION_QUALITY_MULTIPLIER);
  }

  public decreaseQuality(item: Item, amount: number): void {
    item.quality -= amount;
  }

  public decreaseQualityAfterExpiration(item: Item, amount: number): void {
    this.decreaseQuality(item, amount * GildedRose.EXPIRATION_QUALITY_MULTIPLIER);
  }

  public setQualityToMinimum(item: Item): void {
    item.quality = GildedRose.MIN_QUALITY;
  }

  public keepQualityWithinBounds(item: Item): void {
    if (item.quality > GildedRose.MAX_QUALITY) {
      this.setQualityToMaximum(item);
    }

    if (item.quality < GildedRose.MIN_QUALITY) {
      this.setQualityToMinimum(item);
    }
  }

  public setQualityToMaximum(item: Item): void {
    item.quality = GildedRose.MAX_QUALITY;
  }
}

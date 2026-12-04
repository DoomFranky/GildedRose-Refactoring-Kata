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
  private static readonly BACKSTAGE_PASS_FIRST_THRESHOLD = 11;
  private static readonly BACKSTAGE_PASS_SECOND_THRESHOLD = 6;
  private static readonly EXPIRATION_THRESHOLD = 0;
  private static readonly AGED_BRIE = 'Aged Brie';
  private static readonly BACKSTAGE_PASS = 'Backstage passes to a TAFKAL80ETC concert';
  private static readonly SULFURAS = 'Sulfuras, Hand of Ragnaros';
  private static readonly CONJURED = 'Conjured Mana Cake';

  items: Array<Item>;

  constructor(items = [] as Array<Item>) {
    this.items = items;
  }

  updateQuality() {
    for (let i = 0; i < this.items.length; i++) {
      const qualityChange = this.items[i].name == GildedRose.CONJURED
        ? GildedRose.CONJURED_QUALITY_CHANGE
        : GildedRose.QUALITY_CHANGE;

      if (this.items[i].name != GildedRose.AGED_BRIE && this.items[i].name != GildedRose.BACKSTAGE_PASS) {
        if (this.items[i].quality > GildedRose.MIN_QUALITY) {
          if (this.items[i].name != GildedRose.SULFURAS) {
            this.items[i].quality = Math.max(
              GildedRose.MIN_QUALITY,
              this.items[i].quality - qualityChange
            )
          }
        }
      } else {
        if (this.items[i].quality < GildedRose.MAX_QUALITY) {
          this.items[i].quality = this.items[i].quality + GildedRose.QUALITY_CHANGE
          if (this.items[i].name == GildedRose.BACKSTAGE_PASS) {
            if (this.items[i].sellIn < GildedRose.BACKSTAGE_PASS_FIRST_THRESHOLD) {
              if (this.items[i].quality < GildedRose.MAX_QUALITY) {
                this.items[i].quality = this.items[i].quality + GildedRose.QUALITY_CHANGE
              }
            }
            if (this.items[i].sellIn < GildedRose.BACKSTAGE_PASS_SECOND_THRESHOLD) {
              if (this.items[i].quality < GildedRose.MAX_QUALITY) {
                this.items[i].quality = this.items[i].quality + GildedRose.QUALITY_CHANGE
              }
            }
          }
        }
      }
      if (this.items[i].name != GildedRose.SULFURAS) {
        this.items[i].sellIn = this.items[i].sellIn - GildedRose.SELL_IN_CHANGE;
      }
      if (this.items[i].sellIn < GildedRose.EXPIRATION_THRESHOLD) {
        if (this.items[i].name != GildedRose.AGED_BRIE) {
          if (this.items[i].name != GildedRose.BACKSTAGE_PASS) {
            if (this.items[i].quality > GildedRose.MIN_QUALITY) {
              if (this.items[i].name != GildedRose.SULFURAS) {
                this.items[i].quality = Math.max(
                  GildedRose.MIN_QUALITY,
                  this.items[i].quality - qualityChange
                )
              }
            }
          } else {
            this.items[i].quality = GildedRose.MIN_QUALITY
          }
        } else {
          if (this.items[i].quality < GildedRose.MAX_QUALITY) {
            this.items[i].quality = this.items[i].quality + GildedRose.QUALITY_CHANGE
          }
        }
      }
    }

    return this.items;
  }
}

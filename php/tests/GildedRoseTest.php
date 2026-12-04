<?php

declare(strict_types=1);

namespace Tests;

use GildedRose\GildedRose;
use GildedRose\Item;
use PHPUnit\Framework\TestCase;

class GildedRoseTest extends TestCase
{
    public function testNormalItemLosesOneQualityPointBeforeSellIn(): void
    {
        $items = [new Item('+5 Dexterity Vest', 10, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(9, $items[0]->sellIn);
        $this->assertSame(19, $items[0]->quality);
    }

    public function testNormalItemLosesTwoQualityPointsAfterSellIn(): void
    {
        $items = [new Item('+5 Dexterity Vest', 0, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(-1, $items[0]->sellIn);
        $this->assertSame(18, $items[0]->quality);
    }

    public function testNormalItemQualityDoesNotFallBelowZero(): void
    {
        $items = [new Item('+5 Dexterity Vest', 0, 1)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(0, $items[0]->quality);
    }

    public function testConjuredItemLosesTwoQualityPointsBeforeSellIn(): void
    {
        $items = [new Item('Conjured Mana Cake', 10, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(9, $items[0]->sellIn);
        $this->assertSame(18, $items[0]->quality);
    }

    public function testConjuredItemLosesFourQualityPointsAfterSellIn(): void
    {
        $items = [new Item('Conjured Mana Cake', 0, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(-1, $items[0]->sellIn);
        $this->assertSame(16, $items[0]->quality);
    }

    public function testConjuredItemQualityDoesNotFallBelowZero(): void
    {
        $items = [new Item('Conjured Mana Cake', 0, 3)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(-1, $items[0]->sellIn);
        $this->assertSame(0, $items[0]->quality);
    }

    public function testAgedBrieIncreasesInQualityBeforeSellIn(): void
    {
        $items = [new Item('Aged Brie', 10, 10)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(9, $items[0]->sellIn);
        $this->assertSame(11, $items[0]->quality);
    }

    public function testAgedBrieIncreasesTwiceAsFastAfterSellIn(): void
    {
        $items = [new Item('Aged Brie', 0, 10)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(-1, $items[0]->sellIn);
        $this->assertSame(12, $items[0]->quality);
    }

    public function testAgedBrieQualityDoesNotExceedFifty(): void
    {
        $items = [new Item('Aged Brie', 10, 50)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(50, $items[0]->quality);
    }

    public function testBackstagePassIncreasesOneQualityPointWhenSellInIsAboveTen(): void
    {
        $items = [new Item('Backstage passes to a TAFKAL80ETC concert', 11, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(10, $items[0]->sellIn);
        $this->assertSame(21, $items[0]->quality);
    }

    public function testBackstagePassIncreasesTwoQualityPointsWhenSellInIsTen(): void
    {
        $items = [new Item('Backstage passes to a TAFKAL80ETC concert', 10, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(9, $items[0]->sellIn);
        $this->assertSame(22, $items[0]->quality);
    }

    public function testBackstagePassIncreasesThreeQualityPointsWhenSellInIsFive(): void
    {
        $items = [new Item('Backstage passes to a TAFKAL80ETC concert', 5, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(4, $items[0]->sellIn);
        $this->assertSame(23, $items[0]->quality);
    }

    public function testBackstagePassQualityDropsToZeroAfterSellIn(): void
    {
        $items = [new Item('Backstage passes to a TAFKAL80ETC concert', 0, 20)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(-1, $items[0]->sellIn);
        $this->assertSame(0, $items[0]->quality);
    }

    public function testSulfurasDoesNotChange(): void
    {
        $items = [new Item('Sulfuras, Hand of Ragnaros', 10, 80)];
        $gildedRose = new GildedRose($items);
        $gildedRose->updateQuality();

        $this->assertSame(10, $items[0]->sellIn);
        $this->assertSame(80, $items[0]->quality);
    }
}

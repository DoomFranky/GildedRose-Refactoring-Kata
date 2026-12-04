<?php

declare(strict_types=1);

namespace GildedRose;

final class GildedRose
{
    private const MAX_QUALITY = 50;
    private const MIN_QUALITY = 0;
    private const QUALITY_CHANGE = 1;
    private const CONJURED_QUALITY_CHANGE = 2;
    private const SELL_IN_CHANGE = 1;
    private const EXPIRATION_QUALITY_MULTIPLIER = 2;
    private const BACKSTAGE_PASS_LOW_QUALITY_INCREASE_THRESHOLD = 10;
    private const BACKSTAGE_PASS_LOW_QUALITY_INCREASE = 2;
    private const BACKSTAGE_PASS_HIGH_QUALITY_INCREASE_THRESHOLD = 5;
    private const BACKSTAGE_PASS_HIGH_QUALITY_INCREASE = 3;
    private const EXPIRATION_THRESHOLD = 0;
    private const AGED_BRIE = 'Aged Brie';
    private const BACKSTAGE_PASS = 'Backstage passes to a TAFKAL80ETC concert';
    private const SULFURAS = 'Sulfuras, Hand of Ragnaros';
    private const CONJURED = 'Conjured Mana Cake';

    /**
     * @param Item[] $items
     */
    public function __construct(
        private array $items
    ) {
    }

    public function updateQuality(): void
    {
        foreach ($this->items as $item) {
            $this->updateItem($item);
        }
    }

    public function updateItem(Item $item): void
    {
        if ($item->name == self::SULFURAS) {
            return;
        }

        $this->decreaseSellIn($item);
        $this->updateItemQuality($item);
        $this->keepQualityWithinBounds($item);
    }

    public function decreaseSellIn(Item $item): void
    {
        $item->sellIn -= self::SELL_IN_CHANGE;
    }

    public function updateItemQuality(Item $item): void
    {
        if ($item->name == self::AGED_BRIE) {
            $this->updateAgedBrieQuality($item);
        } elseif ($item->name == self::BACKSTAGE_PASS) {
            $this->updateBackstagePassQuality($item);
        } elseif ($item->name == self::CONJURED) {
            $this->updateConjuredQuality($item);
        } else {
            $this->updateRegularItemQuality($item);
        }
    }

    public function updateAgedBrieQuality(Item $item): void
    {
        if ($item->sellIn > self::EXPIRATION_THRESHOLD) {
            $this->increaseQuality($item, self::QUALITY_CHANGE);
        } else {
            $this->increaseQualityAfterExpiration($item, self::QUALITY_CHANGE);
        }
    }

    private function updateBackstagePassQuality(Item $item): void
    {
        if ($item->sellIn >= self::EXPIRATION_THRESHOLD) {
            if ($item->sellIn < self::BACKSTAGE_PASS_HIGH_QUALITY_INCREASE_THRESHOLD) {
                $this->increaseQuality($item, self::BACKSTAGE_PASS_HIGH_QUALITY_INCREASE);
            } elseif ($item->sellIn < self::BACKSTAGE_PASS_LOW_QUALITY_INCREASE_THRESHOLD) {
                $this->increaseQuality($item, self::BACKSTAGE_PASS_LOW_QUALITY_INCREASE);
            } else {
                $this->increaseQuality($item, self::QUALITY_CHANGE);
            }
        } else {
            $this->setQualityToMinimum($item);
        }
    }

    public function updateConjuredQuality(Item $item): void
    {
        if ($item->sellIn > self::EXPIRATION_THRESHOLD) {
            $this->decreaseQuality($item, self::CONJURED_QUALITY_CHANGE);
        } else {
            $this->decreaseQualityAfterExpiration($item, self::CONJURED_QUALITY_CHANGE);
        }
    }

    public function updateRegularItemQuality(Item $item): void
    {
        if ($item->sellIn > self::EXPIRATION_THRESHOLD) {
            $this->decreaseQuality($item, self::QUALITY_CHANGE);
        } else {
            $this->decreaseQualityAfterExpiration($item, self::QUALITY_CHANGE);
        }
    }

    public function increaseQuality(Item $item, int $amount): void
    {
        $item->quality += $amount;
    }

    public function increaseQualityAfterExpiration(Item $item, int $amount): void
    {
        $this->increaseQuality($item, $amount * self::EXPIRATION_QUALITY_MULTIPLIER);
    }

    public function decreaseQuality(Item $item, int $amount): void
    {
        $item->quality -= $amount;
    }

    public function decreaseQualityAfterExpiration(Item $item, int $amount): void
    {
        $this->decreaseQuality($item, $amount * self::EXPIRATION_QUALITY_MULTIPLIER);
    }

    public function setQualityToMinimum(Item $item): void
    {
        $item->quality = self::MIN_QUALITY;
    }

    public function keepQualityWithinBounds(Item $item): void
    {
        if ($item->quality > self::MAX_QUALITY) {
            $this->setQualityToMaximum($item);
        }

        if ($item->quality < self::MIN_QUALITY) {
            $this->setQualityToMinimum($item);
        }
    }

    public function setQualityToMaximum(Item $item): void
    {
        $item->quality = self::MAX_QUALITY;
    }
}

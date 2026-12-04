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
    private const BACKSTAGE_PASS_FIRST_THRESHOLD = 11;
    private const BACKSTAGE_PASS_SECOND_THRESHOLD = 6;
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
            $qualityChange = $item->name == self::CONJURED
                ? self::CONJURED_QUALITY_CHANGE
                : self::QUALITY_CHANGE;

            if ($item->name != self::AGED_BRIE and $item->name != self::BACKSTAGE_PASS) {
                if ($item->quality > self::MIN_QUALITY) {
                    if ($item->name != self::SULFURAS) {
                        $item->quality = max(self::MIN_QUALITY, $item->quality - $qualityChange);
                    }
                }
            } else {
                if ($item->quality < self::MAX_QUALITY) {
                    $item->quality = $item->quality + self::QUALITY_CHANGE;
                    if ($item->name == self::BACKSTAGE_PASS) {
                        if ($item->sellIn < self::BACKSTAGE_PASS_FIRST_THRESHOLD) {
                            if ($item->quality < self::MAX_QUALITY) {
                                $item->quality = $item->quality + self::QUALITY_CHANGE;
                            }
                        }
                        if ($item->sellIn < self::BACKSTAGE_PASS_SECOND_THRESHOLD) {
                            if ($item->quality < self::MAX_QUALITY) {
                                $item->quality = $item->quality + self::QUALITY_CHANGE;
                            }
                        }
                    }
                }
            }

            if ($item->name != self::SULFURAS) {
                $item->sellIn = $item->sellIn - self::SELL_IN_CHANGE;
            }

            if ($item->sellIn < self::EXPIRATION_THRESHOLD) {
                if ($item->name != self::AGED_BRIE) {
                    if ($item->name != self::BACKSTAGE_PASS) {
                        if ($item->quality > self::MIN_QUALITY) {
                            if ($item->name != self::SULFURAS) {
                                $item->quality = max(self::MIN_QUALITY, $item->quality - $qualityChange);
                            }
                        }
                    } else {
                        $item->quality = self::MIN_QUALITY;
                    }
                } else {
                    if ($item->quality < self::MAX_QUALITY) {
                        $item->quality = $item->quality + self::QUALITY_CHANGE;
                    }
                }
            }
        }
    }
}

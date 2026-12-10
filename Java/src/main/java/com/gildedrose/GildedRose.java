package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    private static String AGED_BRIE = "Aged Brie";
    private static String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";
    private static String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static int MAX_QUALITY = 50;
    

    public void updateQuality() {
        for (Item item : items) {
            if (item.name.equals(SULFURAS)) {
                continue;
            }

            if (item.name.equals(AGED_BRIE)) {
                if (item.quality < MAX_QUALITY) item.quality++;
                item.sellIn--;
                if (item.sellIn < 0 && item.quality < MAX_QUALITY) item.quality++;

            } else if (item.name.equals(BACKSTAGE)) {
                if (item.quality < MAX_QUALITY) item.quality++;
                if (item.sellIn < 11 && item.quality < MAX_QUALITY) item.quality++;
                if (item.sellIn < 6 && item.quality < MAX_QUALITY) item.quality++;
                item.sellIn--;
                if (item.sellIn < 0) item.quality = 0;

            } else {
                if (item.quality > 0) item.quality--;
                item.sellIn--;
                if (item.sellIn < 0 && item.quality > 0) item.quality--;
            }
        }
    }
}

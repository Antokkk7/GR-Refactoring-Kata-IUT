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
    
    public void increasedQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
                item.quality++;
            }
    }

    public void decreasedQuality(Item item) {
    if (item.quality > 0) {
        item.quality--;
    }
}

    public void updateQuality() {
        for(Item item : items) {
            updateQualityFor(item);
        }
    }


    public void updateQualityFor(Item item) {

        if (item.name.equals(SULFURAS)) {
            return;
        } 

        item.sellIn--;

        if (item.name.equals(AGED_BRIE)) {
            increasedQuality(item);
            if (item.sellIn < 0) {
                increasedQuality(item);
            }
        } else if (item.name.equals(BACKSTAGE)) {
            increasedQuality(item);
            
            if (item.sellIn < 10) {
                increasedQuality(item);
            }

            if (item.sellIn < 5) {
                increasedQuality(item);
            }

            if (item.sellIn < 0) {
                item.quality = 0;
            }
        } else { 
            decreasedQuality(item);
            if (item.sellIn < 0) {
                decreasedQuality(item);
            }
        }
    }
}

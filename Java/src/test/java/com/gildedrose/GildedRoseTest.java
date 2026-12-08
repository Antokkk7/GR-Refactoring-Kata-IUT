package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.approvaltests.combinations.CombinationApprovals;

class GildedRoseTest {
    
    @Test
    void foo() {
        // GIVEN
        Item[] items = new Item[] { new Item("foo", 0, 0) };
        
        //THEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //WHEN
        assertEquals("foo", app.items[0].name);
    }

    @Test
    void testMultipleItems() {
        String[] name = {"sword", "Aged Brie", "Backstage passes to a TAFKAL80ETC concert", "Sulfuras, Hand of Ragnaros"};
        Integer[] sellIn = {Integer.MIN_VALUE, -15, -6, -1, 0, 1, 2, 5, 6, 8, 10, 11, 12, 18, Integer.MAX_VALUE};
        Integer[] quality = {Integer.MIN_VALUE, -15, -6, -1, 0, 1, 2, 5, 6, 8, 10, 11, 12, 18, 47, 49, 50, 51, Integer.MAX_VALUE};

        CombinationApprovals.verifyAllCombinations(this::doUpdateQuality, name, sellIn, quality);

    }

    private String doUpdateQuality(String name, int sellIn, int quality) {
        Item[] items = new Item[] { new Item(name, sellIn, quality) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        return app.items[0].toString();
    }

    // mes tests
    
    @Test 
    void isStillGood() {
        // GIVEN
        Item[] items = new Item[] { new Item("Produit frauduleux", 1, 10) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(9, app.items[0].quality);
    }

    @Test 
    void isTimePassing() {
        // GIVEN
        Item[] items = new Item[] { new Item("Produit nul", 5, 1) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(4, app.items[0].sellIn);
    }

    @Test 
    void isOver() {
        // GIVEN
        Item[] items = new Item[] { new Item("Soupe magique", 0, 5) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(3, app.items[0].quality);
    }

    @Test 
    void isNeverBad() {
        // GIVEN
        Item[] items = new Item[] { new Item("Poudre de fer", 0, 0) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(0, app.items[0].quality);
    }

    @Test 
    void isAlreadyBad() {
        // GIVEN
        Item[] items = new Item[] { new Item("Poudre de fer", -2, 0) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(0, app.items[0].quality);
    }

    @Test
    void isAgedBrieAging() {
        //GIVEN
        Item[] items = new Item[] { new Item("Aged Brie", 5, 8) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(9, app.items[0].quality);
    }

    @Test
    void isAgedBrieReallyAging() {
        //GIVEN
        Item[] items = new Item[] { new Item("Aged Brie", 5, 8) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        app.updateQuality();
        
        //THEN
        assertEquals(10, app.items[0].quality);
    }

    @Test
    void isBriePoweringUp() {
        //GIVEN
        Item[] items = new Item[] { new Item("Aged Brie", 4, 49) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void isBrieChangingDay() {
        //GIVEN
        Item[] items = new Item[] { new Item("Aged Brie", 4, 49) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(3, app.items[0].sellIn);
    }

    @Test
    void isAgebBrieOP() {
        //GIVEN
        Item[] items = new Item[] { new Item("Aged Brie", -8, 44) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();

        //THEN
        assertEquals(46, app.items[0].quality);
        
    }

    @Test
    void isSulfurasNotChangingDay() {
        //GIVEN
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 2, 30) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(2, app.items[0].sellIn);
    }

    @Test
    void isSulfurasTankingTime() {
        //GIVEN
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", -4, 30) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(30, app.items[0].quality);
    }

    @Test
    void isSulfuraMaxQual() {
        //GIVEN
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 5, 70) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(70, app.items[0].quality);
    }

    @Test
    void isTicketGainingValueInTime() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 12, 10) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(11, app.items[0].quality);
    }

    @Test
    void isTicketGainingValueALotOfFrom10() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 10) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(12, app.items[0].quality);
    }

    @Test
    void isTicketGainingValueALotOfFrom5() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 10) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        
        //THEN
        assertEquals(13, app.items[0].quality);
    }

    @Test
    void isTicketGainingValueInAWeek() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 12, 10) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        while (app.items[0].sellIn != 5) {
            app.updateQuality();
        }
        
        //THEN
        assertEquals(22, app.items[0].quality);
    }

    @Test
    void isTicketStillValuableAfter() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 30) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();

        //THEN
        assertEquals(0, app.items[0].quality);
    }

    @Test
    void isTicketUpToMaxQuality() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();

        //THEN
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void isTicketUpToMaxQuality2() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 48) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();

        //THEN
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void isTicketAtMaxQuality() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 50) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();

        //THEN
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void isTicketMissed() {
        //GIVEN
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 1, 20) };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        app.updateQuality();
        app.updateQuality();

        //THEN
        assertEquals(0, app.items[0].quality);
    }

    @Test
    void isPackageUpdated() {
        //GIVEN
        Item[] items = new Item[] { 
            new Item("Backstage passes to a TAFKAL80ETC concert", 4, 25),
            new Item("Aged Brie", 3, 10),
            new Item("Sulfuras, Hand of Ragnaros", 20, 67) 
        };
        
        //WHEN
        GildedRose app = new GildedRose(items);
        app.updateQuality();

        //THEN
        assertEquals(28, app.items[0].quality);
        assertEquals(11, app.items[1].quality);
        assertEquals(67, app.items[2].quality);
    }
}

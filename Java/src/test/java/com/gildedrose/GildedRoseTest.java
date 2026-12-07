package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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



}

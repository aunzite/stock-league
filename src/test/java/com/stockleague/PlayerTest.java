package com.stockleague;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlayerTest {

    @Test
    void buyingTakesMoneyOut() {
        Player player = new Player("Aun");

        assertEquals("Aun", player.getName());
        assertTrue(player.buy("AAPL", 3, 2550));
        assertEquals(1000000-(3*2550), player.getCashCents());
        assertEquals(3, player.getShares("AAPL"));
    }
    @Test
    void buyingTwiceAddsShares() {
        Player player = new Player("Aun");

        player.buy("AAPL", 3, 2550);
        player.buy("AAPL", 2, 2550);

        assertEquals(5, player.getShares("AAPL"));
    }
    @Test
    void differentStocksStaySeparate() {
        Player player = new Player("Aun");

        player.buy("AAPL", 3, 2550);
        player.buy("TSLA", 10, 2550);

        assertEquals(3, player.getShares("AAPL"));
        assertEquals(10, player.getShares("TSLA"));
    }
}

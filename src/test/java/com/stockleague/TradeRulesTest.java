package com.stockleague;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TradeRulesTest {

    @Test
    void threeSharesAt25Dollars50() {
        assertEquals(7650, TradeRules.cost(3, 2550));
    }

    @Test
    void canBuyWithExactlyEnoughCash() {
        assertTrue(TradeRules.canBuy(7650, 3, 2550));
    }

    @Test
    void cannotBuyWhenOneCentShort() {
        assertFalse(TradeRules.canBuy(7649, 3, 2550));
    }

    @Test
    void cannotBuyZeroOrNegativeShares() {
        assertFalse(TradeRules.canBuy(100000, 0, 2550));
        assertFalse(TradeRules.canBuy(100000, -5, 2550));
    }
}

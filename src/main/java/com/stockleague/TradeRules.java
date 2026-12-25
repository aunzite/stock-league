package com.stockleague;

// Rules for buying a stock. All money is in cents.
public class TradeRules {

    // Total price of an order
    public static long cost(int shares, long priceCents) {
        return shares*priceCents;
    }

    // True if the player has enough cash and is buying at least one share
    public static boolean canBuy(long cashCents, int shares, long priceCents) {

        if (cashCents >= cost(shares, priceCents) && shares > 0){
            return true;
        }
        else{
            return false;
        }
    }
}

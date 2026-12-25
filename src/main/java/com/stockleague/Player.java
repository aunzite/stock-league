package com.stockleague;
import java.util.HashMap;
import java.util.Map;

public class Player {
    private String name;
    private long cashCents;
    private Map<String, Integer> shares = new HashMap<>();

    Player(String name){
        this.name = name;
        cashCents = 1000000;
    }

    public String getName(){
        return name;
    }

    public long getCashCents(){
        return cashCents;
    }

    public int getShares(String symbol){
        return shares.getOrDefault(symbol, 0);
    }

    public boolean buy(String symbol, int amount, long priceCents){
        if (TradeRules.canBuy(getCashCents(), amount, priceCents)){
            cashCents -= TradeRules.cost(amount, priceCents);
            shares.put(symbol, amount + getShares(symbol));
            return true;
        }
        else{
            return false;
        }
    }
}

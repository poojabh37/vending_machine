package org.example.vendingmachine;

import lombok.Getter;
import lombok.Setter;
import org.example.vendingmachine.dto.Coin;

import javax.naming.InsufficientResourcesException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class CoinInventory {

    private int totalAmount = 0;
    private Map<Coin, Integer> totalCoinToQty = new HashMap<>();
    private Map<Coin, Integer> currentCoinToQty = new HashMap<>();
    private int currentAmount = 0;

    public CoinInventory() {
        add10CoinsOfEachValue();
    }

    private void add10CoinsOfEachValue() {
        for (Coin coin : Coin.values()) {
            totalCoinToQty.put(coin, 10);
            this.totalAmount += coin.getValue() * 10;
        }
    }

    public void insertCoin(Coin coin) {
        System.out.printf("Inserted coin of value %s%n", coin.getValue());
        currentCoinToQty.put(coin, currentCoinToQty.getOrDefault(coin, 0) + 1);
        currentAmount += coin.getValue();
        totalCoinToQty.put(coin, totalCoinToQty.getOrDefault(coin, 0) + 1);
        totalAmount += coin.getValue();
    }

    public void dispense(int amount) throws InsufficientResourcesException {
        System.out.printf("Dispensing change %s%n", amount);
        Map<Coin, Integer> changeCoinToQty = getChangeCoinToQty(amount);
        dispenseChange(changeCoinToQty);
    }

    private Map<Coin, Integer> getChangeCoinToQty(int change) throws InsufficientResourcesException {
        Map<Coin, Integer> changeCoinToQty = new HashMap<>();
        List<Coin> coinsDesc = Arrays.stream(Coin.values())
                .sorted((c1, c2) -> c2.getValue() - c1.getValue()).toList();
        while (change > 0) {
            boolean ableToDispense = false;
            for (Coin coin : coinsDesc) {
                int totalCoinQty = totalCoinToQty.getOrDefault(coin, 0);
                while (totalCoinQty > 0 && change >= coin.getValue()) {
                    int count = changeCoinToQty.getOrDefault(coin, 0);
                    changeCoinToQty.put(coin, count + 1);
                    change = change - coin.getValue();
                    totalCoinQty--;
                    totalCoinToQty.put(coin, totalCoinQty);
                    ableToDispense = true;
                }
            }
            if (!ableToDispense) {
                throw new InsufficientResourcesException("Insufficient coins to return full change. Transaction cancelled.");
            }
        }
        return changeCoinToQty;
    }

    private void dispenseChange(Map<Coin, Integer> changeCoinToQty) {
        changeCoinToQty.entrySet()
                .stream()
                .filter(e -> e.getValue() > 0)
                .forEach(e ->
                        System.out.printf("Dispensing coins, coin: %s, qty: %s%n", e.getKey().getValue(), e.getValue()));
    }

    public void reset() {
        currentAmount = 0;
        currentCoinToQty = new HashMap<>();
    }
}

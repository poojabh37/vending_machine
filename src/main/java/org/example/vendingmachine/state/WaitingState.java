package org.example.vendingmachine.state;

import org.example.vendingmachine.CoinInventory;
import org.example.vendingmachine.VendingMachine;
import org.example.vendingmachine.dto.Coin;
import org.example.vendingmachine.dto.StateType;

public class WaitingState implements VendingMachineState {

    private final VendingMachine vendingMachine;

    public WaitingState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void selectProduct(int slotId) {
        System.out.println("Insert coins first");
    }

    @Override
    public void insertCoin(Coin coin) {
        if (coin == null) {
            System.out.println("Please insert valid coin");
            return;
        }
        CoinInventory coinInventory = vendingMachine.getCoinInventory();
        coinInventory.insertCoin(coin);
        System.out.printf("Amount received : %s%n", coinInventory.getCurrentAmount());
        vendingMachine.changeState(StateType.HAS_MONEY);
    }

    @Override
    public void dispenseItem() {
        System.out.println("Please insert the coins first");
    }

    @Override
    public void cancel() {
        System.out.println("Transaction Cancelled, no money to refund");
    }

}

package org.example.vendingmachine.state;

import org.example.vendingmachine.CoinInventory;
import org.example.vendingmachine.VendingMachine;
import org.example.vendingmachine.dto.Coin;

public class ItemSelectedState implements VendingMachineState {

    private final VendingMachine vendingMachine;

    public ItemSelectedState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void selectProduct(int slotId) {
        System.out.println("Item already selected");
    }

    @Override
    public void insertCoin(Coin coin) {
        System.out.println("Item already selected");
    }

    @Override
    public void dispenseItem() {
        System.out.println("Dispensing item");
        vendingMachine.getItemInventory().dispenseItem(vendingMachine.getSelectedItemCode());
        vendingMachine.returnChange();
        vendingMachine.resetState();
    }

    @Override
    public void cancel() {
        CoinInventory coinInventory = vendingMachine.getCoinInventory();
        System.out.printf("Transaction cancelled, Refunding amount: %s%n", coinInventory.getCurrentAmount());
        vendingMachine.refundMoneyAndReset();
    }

}

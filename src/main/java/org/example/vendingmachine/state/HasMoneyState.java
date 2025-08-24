package org.example.vendingmachine.state;

import org.example.vendingmachine.CoinInventory;
import org.example.vendingmachine.VendingMachine;
import org.example.vendingmachine.dto.Coin;
import org.example.vendingmachine.dto.StateType;

public class HasMoneyState implements VendingMachineState {

    private final VendingMachine vendingMachine;
    private final CoinInventory coinInventory;

    public HasMoneyState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
        this.coinInventory = vendingMachine.getCoinInventory();
    }

    @Override
    public void selectProduct(int slotId) {
        if (!vendingMachine.isAvailable(slotId)) {
            System.out.println("Item not available, please select another item");
            return;
        }
        if (!vendingMachine.isFullAmountReceived(slotId)) {
            System.out.println("Insufficient balance. Please insert more coins.");
            return;
        }
        vendingMachine.setSelectedItemCode(slotId);
        vendingMachine.changeState(StateType.ITEM_SELECTED);
        System.out.printf("Item selected : %s%n", slotId);

    }

    @Override
    public void insertCoin(Coin coin) {
        coinInventory.insertCoin(coin);
        System.out.printf("Amount received : %s%n", coinInventory.getCurrentAmount());
    }

    @Override
    public void dispenseItem() {
        System.out.println("Please select product first");
    }

    @Override
    public void cancel() {
        System.out.printf("Transaction cancelled, Refunding amount: %s%n", coinInventory.getCurrentAmount());
        vendingMachine.refundMoneyAndReset();
    }

}

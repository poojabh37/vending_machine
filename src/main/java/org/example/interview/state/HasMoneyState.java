package org.example.interview.state;

import lombok.AllArgsConstructor;
import org.example.interview.dto.ItemSlot;
import org.example.interview.dto.VendingMachine;
import org.example.interview.enums.Coin;
import org.example.interview.enums.StateType;

@AllArgsConstructor
public class HasMoneyState implements VendingMachineState {

    private VendingMachine vendingMachine;

    @Override
    public void insertCoin(Coin coin) {
        if (coin == null) {
            System.out.println("Please enter valid coin");
            return;
        }
        int currBal = vendingMachine.getBalance();
        vendingMachine.setBalance(currBal + coin.getValue());
    }

    @Override
    public void selectItem(int slotId) {
        try {
            ItemSlot itemSlot = vendingMachine.getItemSlot(slotId);
            if (!vendingMachine.isFullAmountReceived(itemSlot)) {
                System.out.println("Please insert more coins");
                return;
            }
            vendingMachine.setSelectedSlotId(slotId);
            vendingMachine.changeState(StateType.PRODUCT_SELECTED);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void cancel() {
        System.out.printf("Transaction Cancelled, Refunding Amount: Rs %s%n", vendingMachine.getBalance());
        vendingMachine.reset();
    }

    @Override
    public void dispense() {
        System.out.println("Please select item first");
    }
}

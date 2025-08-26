package org.example.interview.state;

import lombok.AllArgsConstructor;
import org.example.interview.dto.ItemSlot;
import org.example.interview.dto.VendingMachine;
import org.example.interview.enums.Coin;
import org.example.interview.exception.InvalidSlotException;

@AllArgsConstructor
public class HasMoneyState implements VendingMachineState {

    private final VendingMachine vendingMachine;

    @Override
    public void insertCoin(Coin coin) {
        if (coin == null) {
            System.out.println("Please insert valid coin");
            return;
        }
        vendingMachine.addBalance(coin.getValue());
    }

    @Override
    public void selectItem(int slotId) {
        try {
            if (isValidSelectedItem(slotId)) return;
            vendingMachine.setSelectedSlotId(slotId);
            vendingMachine.setState(new ProductSelectedState(vendingMachine));
        } catch (InvalidSlotException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean isValidSelectedItem(int slotId) throws InvalidSlotException {
        ItemSlot itemSlot = vendingMachine.getItemSlot(slotId);
        if (!vendingMachine.isFullAmountReceived(itemSlot)) {
            System.out.println("Please insert more coins");
            return true;
        }
        return false;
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

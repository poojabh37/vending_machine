package org.example.interview.state;

import lombok.AllArgsConstructor;
import org.example.interview.dto.VendingMachine;
import org.example.interview.enums.Coin;

@AllArgsConstructor
public class ProductSelectedState implements VendingMachineState {

    private final VendingMachine vendingMachine;

    @Override
    public void insertCoin(Coin coin) {
        System.out.println("Full Amount Received. Please wait till item is dispensed");
    }

    @Override
    public void selectItem(int slotId) {
        System.out.println("Item already selected. Please wait till item is dispensed");
    }

    @Override
    public void cancel() {
        System.out.printf("Transaction Cancelled, Refunding Amount: Rs %s%n", vendingMachine.getBalance());
        vendingMachine.reset();    }

    @Override
    public void dispense()  {
        System.out.printf("Dispensing item %s%n", vendingMachine.getSelectedSlotId());
        vendingMachine.reduceQtyOfSelectedItem();
        vendingMachine.returnChange();
        vendingMachine.reset();
    }
}

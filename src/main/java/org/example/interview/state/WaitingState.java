package org.example.interview.state;

import lombok.AllArgsConstructor;
import org.example.interview.dto.VendingMachine;
import org.example.interview.enums.Coin;

@AllArgsConstructor
public class WaitingState implements VendingMachineState {

    private final VendingMachine vendingMachine;

    @Override
    public void insertCoin(Coin coin) {
        if (coin == null) {
            System.out.println("Please insert valid coin");
            return;
        }
        vendingMachine.addBalance(coin.getValue());
        vendingMachine.setState(new HasMoneyState(vendingMachine));
    }

    @Override
    public void selectItem(int slotId) {
        System.out.println("Please insert coins before selecting an item");
    }

    @Override
    public void cancel() {
        System.out.println("Cancelling Transaction. Nothing to refund");
    }

    @Override
    public void dispense() {
        System.out.println("Please insert coins first");
    }
}

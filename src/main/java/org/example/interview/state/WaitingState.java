package org.example.interview.state;

import lombok.AllArgsConstructor;
import org.example.interview.dto.VendingMachine;
import org.example.interview.enums.Coin;
import org.example.interview.enums.StateType;

@AllArgsConstructor
public class WaitingState implements VendingMachineState {

    private VendingMachine vendingMachine;

    @Override
    public void insertCoin(Coin coin) {
        if (coin == null) {
            System.out.println("Please enter valid coin");
            return;
        }
        int currBal = vendingMachine.getBalance();
        vendingMachine.setBalance(currBal + coin.getValue());
        vendingMachine.changeState(StateType.HAS_MONEY);
    }

    @Override
    public void selectItem(int slotId) {
        System.out.println("Please insert coins first");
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

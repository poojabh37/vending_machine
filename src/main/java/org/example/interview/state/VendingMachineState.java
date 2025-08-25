package org.example.interview.state;

import org.example.interview.enums.Coin;

public interface VendingMachineState {

    void insertCoin(Coin coin);

    void selectItem(int slotId);

    void cancel();

    void dispense();
}

package org.example.vendingmachine.state;

import org.example.vendingmachine.dto.Coin;

public interface VendingMachineState {

    void insertCoin(Coin coin);

    void selectProduct(int slotId);

    void dispenseItem();

    void cancel();

}

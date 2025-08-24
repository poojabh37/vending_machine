package org.example.vendingmachine;

import lombok.Data;
import org.example.vendingmachine.dto.Coin;
import org.example.vendingmachine.dto.ItemInventory;
import org.example.vendingmachine.dto.ItemSlot;
import org.example.vendingmachine.dto.StateType;
import org.example.vendingmachine.state.HasMoneyState;
import org.example.vendingmachine.state.ItemSelectedState;
import org.example.vendingmachine.state.VendingMachineState;
import org.example.vendingmachine.state.WaitingState;

import javax.naming.InsufficientResourcesException;
import java.util.List;

@Data
public class VendingMachine {

    private VendingMachineState state;
    private ItemInventory itemInventory;
    private Integer selectedItemCode;
    private CoinInventory coinInventory;

    public VendingMachine(List<ItemSlot> itemSlots) {
        changeState(StateType.WAITING);
        coinInventory = new CoinInventory();
        itemInventory = new ItemInventory(itemSlots);
    }

    public void dispenseItem() {
        state.dispenseItem();
    }

    public void showInventory() {
        itemInventory.display();
    }

    public void selectItem(int slotId) {
        state.selectProduct(slotId);
    }

    public void cancel() {
        state.cancel();
    }

    public void addCoin(Coin coin) {
        state.insertCoin(coin);
    }

    public void changeState(StateType stateType) {
        switch (stateType) {
            case WAITING:
                this.state = new WaitingState(this);
                break;
            case HAS_MONEY:
                this.state = new HasMoneyState(this);
                break;
            case ITEM_SELECTED:
                this.state = new ItemSelectedState(this);
                break;
            default:
                throw new RuntimeException("Invalid state");
        }
    }

    public boolean isAvailable(int slotId) {
        return itemInventory.hasItem(slotId);
    }

    public boolean isFullAmountReceived(int slotId) {
        int itemPrice = itemInventory.getItemPrice(slotId);
        return coinInventory.getCurrentAmount() >= itemPrice;
    }

    public void refundMoneyAndReset() {
        int refundAmt = coinInventory.getCurrentAmount();
        dispenseCoins(refundAmt);
        resetState();
    }

    public void returnChange() {
        int change = getChange();
        if (change <= 0) return;
        dispenseCoins(change);
    }

    private int getChange() {
        int itemPrice = itemInventory.getItemPrice(selectedItemCode);
        int currentAmount = coinInventory.getCurrentAmount();
        if (currentAmount <= itemPrice) {
            System.out.println("No change to return");
            return 0;
        }
        return currentAmount - itemPrice;
    }

    private void dispenseCoins(int amount) {
        try {
            coinInventory.dispense(amount);
        } catch (InsufficientResourcesException e) {
            System.out.println(e.getMessage());
            coinInventory.reset();
            resetState();
        }
    }

    public void resetState() {
        selectedItemCode = null;
        coinInventory.reset();
        state = new WaitingState(this);
    }

}

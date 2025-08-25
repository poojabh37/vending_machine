package org.example.interview.dto;

import lombok.Data;
import org.example.interview.enums.Coin;
import org.example.interview.enums.StateType;
import org.example.interview.exception.InsufficientQuantityException;
import org.example.interview.exception.InvalidSlotException;
import org.example.interview.state.HasMoneyState;
import org.example.interview.state.ProductSelectedState;
import org.example.interview.state.VendingMachineState;
import org.example.interview.state.WaitingState;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Data
public class VendingMachine {

    private Map<Integer, ItemSlot> slotIdToItemSlot;
    private VendingMachineState state;
    private Integer selectedSlotId;
    private int balance = 0;

    public VendingMachine(List<ItemSlot> itemSlots) {
        initItemSlots(itemSlots);
        changeState(StateType.WAITING);
    }

    private void initItemSlots(List<ItemSlot> itemSlots) {
        int slotId = 101;
        slotIdToItemSlot = new LinkedHashMap<>();
        for (ItemSlot itemSlot : itemSlots) {
            slotIdToItemSlot.put(slotId, itemSlot);
            slotId++;
        }
    }

    public ItemSlot getItemSlot(Integer slotId) throws Exception {
        validateSlotId(slotId);
        ItemSlot itemSlot = slotIdToItemSlot.get(slotId);
        validateSufficientQtyAvailable(itemSlot);
        return itemSlot;
    }

    private void validateSlotId(Integer slotId) throws InvalidSlotException {
        if (slotId == null || !slotIdToItemSlot.containsKey(slotId)) {
            throw new InvalidSlotException("Invalid slot id");
        }
    }

    private static void validateSufficientQtyAvailable(ItemSlot itemSlot) throws InsufficientQuantityException {
        if (itemSlot.getQuantity() <= 0) {
            throw new InsufficientQuantityException(String.format("Insufficient quantity of %s, " +
                            "please select a different item",
                    itemSlot.getItem().getName()));
        }
    }

    public boolean isFullAmountReceived(ItemSlot itemSlot) {
        int price = itemSlot.getItem().getPrice();
        return balance >= price;
    }

    public void changeState(StateType stateType) {
        this.state = getState(stateType);
    }

    private VendingMachineState getState(StateType stateType) {
        return switch (stateType) {
            case WAITING -> new WaitingState(this);
            case HAS_MONEY -> new HasMoneyState(this);
            case PRODUCT_SELECTED -> new ProductSelectedState(this);
        };

    }

    public void reset() {
        System.out.println("Resetting Vending Machine state");
        this.balance = 0;
        this.selectedSlotId = null;
        changeState(StateType.WAITING);
    }

    public void reduceQtyOfSelectedItem() {
        try {
            ItemSlot itemSlot = getItemSlot(selectedSlotId);
            itemSlot.reduceQty();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void returnChange() {
        try {
            ItemSlot itemSlot = getItemSlot(selectedSlotId);
            int price = itemSlot.getItem().getPrice();
            int change = balance - price;
            System.out.printf("Returning change: Rs %s%n", change);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void showInventory() {
        slotIdToItemSlot.forEach((slotId, itemSlot) -> {
            Item item = itemSlot.getItem();
            System.out.printf("SlotId: %s, ItemName: %s, ItemPrice: %s, Qty: %s%n",
                    slotId, item.getName(), item.getPrice(), itemSlot.getQuantity());
        });
    }

    public void addCoin(Coin coin) {
        this.state.insertCoin(coin);
    }

    public void selectProduct(int slotId) {
        this.state.selectItem(slotId);
    }

    public void cancel() {
        this.state.cancel();
    }

    public void dispenseItem() {
        this.state.dispense();
    }
}

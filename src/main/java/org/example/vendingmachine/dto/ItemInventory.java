package org.example.vendingmachine.dto;

import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class ItemInventory {

    private Map<Integer, ItemSlot> slotIdToItemSlot;

    public ItemInventory(List<ItemSlot> itemSlots) {
        int slotId = 101;
        slotIdToItemSlot = new HashMap<>();
        for (ItemSlot itemSlot : itemSlots) {
            itemSlot.setSlotId(slotId);
            slotIdToItemSlot.put(slotId, itemSlot);
            slotId++;
        }
    }

    public boolean hasItem(int slotId) {
        ItemSlot itemSlot = getItemSlot(slotId);
        return itemSlot.getQuantity() > 0;
    }

    public int getItemPrice(Integer selectedItemCode) {
        ItemSlot itemSlot = getItemSlot(selectedItemCode);
        return itemSlot.getItem().getPrice();
    }

    public void dispenseItem(int slotId) {
        ItemSlot itemSlot = getItemSlot(slotId);
        itemSlot.reduceQty();
    }

    public ItemSlot getItemSlot(int slotId) {
        ItemSlot itemSlot = slotIdToItemSlot.get(slotId);
        if (itemSlot == null) {
            throw new RuntimeException("Invalid slot id");
        }
        return itemSlot;
    }

    public void display() {
        slotIdToItemSlot.forEach((slotId, itemSlot) -> {
            Item item = itemSlot.getItem();
            System.out.printf("SlotId: %s, ItemName: %s, ItemPrice: %s, Qty: %s%n",
                    slotId, item.getName(), item.getPrice(), itemSlot.getQuantity());
        });
    }
}

package org.example.vendingmachine.dto;

import lombok.Data;

@Data
public class ItemSlot {

    private int slotId;
    private int quantity;
    private Item item;

    public ItemSlot(Item item, int quantity) {
        this.quantity = quantity;
        this.item = item;
    }

    public boolean reduceQty() {
        if (quantity == 0) {
            System.out.println("Insufficient qty of item");
            return false;
        }
        quantity--;
        System.out.printf("Dispensing %s, remaining quantity %s%n", item.getName(), quantity);
        return true;
    }

}

package org.example.interview.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.interview.exception.InsufficientQuantityException;
import org.example.interview.exception.InvalidRestockQuantityException;

@AllArgsConstructor
@Getter
public class ItemSlot {

    private int id;
    private Item item;
    private int quantity;

    public ItemSlot(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public void reduceQty() {
        if (quantity <= 0) {
            throw new InsufficientQuantityException(String.format("Insufficient Qty of Item: %s", item.getName()));
        }
        quantity--;
    }

    public void restock(int quantity) {
        if (quantity <= 0) {
            throw new InvalidRestockQuantityException(String.format("Invalid restock Qty of Item: %s", item.getName()));
        }
        this.quantity += quantity;
    }

}

package org.example.interview.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.interview.exception.InsufficientQuantityException;

@AllArgsConstructor
@Data
public class ItemSlot {

    private int id;
    private Item item;
    private int quantity;

    public ItemSlot(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public void reduceQty() throws InsufficientQuantityException {
        if(quantity <= 0) {
            throw new InsufficientQuantityException(String.format("Insufficient Qty of Item: %s", item.getName()));
        }
        quantity--;
    }
}

package org.example.interview;

import org.example.interview.dto.Item;
import org.example.interview.dto.ItemSlot;
import org.example.interview.dto.VendingMachine;
import org.example.interview.enums.Coin;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Initialize vending machine
        List<ItemSlot> itemSlots = new ArrayList<>();
        itemSlots.add(new ItemSlot(new Item("Coke", 25), 5));
        itemSlots.add(new ItemSlot(new Item("Pepsi", 30), 3));
        itemSlots.add(new ItemSlot(new Item("Snickers", 15), 10));

        VendingMachine vm = new VendingMachine(itemSlots);

        // Show available products
        vm.showInventory();

        System.out.println("\n--- Scenario 1: Purchase Coke ---");
        vm.addCoin(Coin.TEN_RUPEE);
        vm.addCoin(Coin.TEN_RUPEE);
        vm.selectProduct(101);
        vm.dispenseItem();
        vm.addCoin(Coin.TEN_RUPEE); // CurrentBalance = 30
        vm.selectProduct(101); // Price = 25
        vm.dispenseItem();


        System.out.println("\n--- Scenario 2: Purchase Snickers with insufficient coins ---");
        vm.addCoin(Coin.TEN_RUPEE); // CurrentBalance = 10
        vm.selectProduct(103); // Price = 15
        vm.dispenseItem();
        vm.addCoin(Coin.FIVE_RUPEE);     // Now CurrentBalance = 15
        vm.selectProduct(103);
        vm.dispenseItem();


        System.out.println("\n--- Scenario 3: Cancel transaction ---");
        vm.addCoin(Coin.TEN_RUPEE);
        vm.addCoin(Coin.TWO_RUPEE);
        vm.cancel();                  // Should refund 12

        System.out.println("\n--- Final Products ---");
        vm.showInventory();
    }
}


package org.example;

import org.example.vendingmachine.dto.Coin;
import org.example.vendingmachine.dto.Item;
import org.example.vendingmachine.dto.ItemSlot;
import org.example.vendingmachine.VendingMachine;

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
        vm.addCoin(Coin.TEN_RUPEES);
        vm.addCoin(Coin.TEN_RUPEES);
        vm.selectItem(101);
        vm.dispenseItem();
        vm.addCoin(Coin.TEN_RUPEES); // CurrentBalance = 30
        vm.selectItem(101); // Price = 25
        vm.dispenseItem();


        System.out.println("\n--- Scenario 2: Purchase Snickers with insufficient coins ---");
        vm.addCoin(Coin.TEN_RUPEES); // CurrentBalance = 10
        vm.selectItem(103); // Price = 15
        vm.dispenseItem();
        vm.addCoin(Coin.FIVE_RUPEES);     // Now CurrentBalance = 15
        vm.selectItem(103);
        vm.dispenseItem();


        System.out.println("\n--- Scenario 3: Cancel transaction ---");
        vm.addCoin(Coin.TEN_RUPEES);
        vm.addCoin(Coin.TWO_RUPEE);
        vm.cancel();                  // Should refund 12

        System.out.println("\n--- Final Products ---");
        vm.showInventory();
    }
}


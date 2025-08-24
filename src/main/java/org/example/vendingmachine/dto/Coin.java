package org.example.vendingmachine.dto;

import lombok.Getter;

@Getter
public enum Coin {

    ONE_RUPEE(1),
    TWO_RUPEE(2),
    FIVE_RUPEES(5),
    TEN_RUPEES(10),
    TWENTY_RUPEES(20);

    private final int value;

    Coin(int value) {
        this.value = value;
    }

}
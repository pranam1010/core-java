package com.bank.atmmachine.impl;

import com.bank.atmmachine.card.Card;

public class HDFCImpl implements Card {
    @Override
    public void inserted() {
        System.out.println("HDFC card is inserted");
    }
}

package com.bank.atmmachine.impl;

import com.bank.atmmachine.card.Card;

public class KarnatakaImpl implements Card {
    @Override
    public void inserted() {
        System.out.println("Karnataka card is inserted");
    }
}

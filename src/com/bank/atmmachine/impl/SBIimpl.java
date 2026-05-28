package com.bank.atmmachine.impl;

import com.bank.atmmachine.card.Card;

public class SBIimpl implements Card {
    @Override
    public void inserted() {
        System.out.println("SBI card is inserted ");
    }
}

package com.bank.atmmachine;

import com.bank.atmmachine.card.Card;
import com.bank.atmmachine.impl.HDFCImpl;
import com.bank.atmmachine.impl.KarnatakaImpl;
import com.bank.atmmachine.impl.SBIimpl;

public class Executor {
    public static void main(String[] args) {
        Card card=new SBIimpl();
        card.inserted();

        Card card1=new KarnatakaImpl();
        card1.inserted();

        Card card2=new HDFCImpl();
        card2.inserted();
    }
}

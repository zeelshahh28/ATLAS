package com.atlas.model;

public class DefaultEvent {

    private Bank bank;
    private int round;
    private double capitalAtDefault;

    public DefaultEvent(Bank bank, int round, double capitalAtDefault) {
        this.bank = bank;
        this.round = round;
        this.capitalAtDefault = capitalAtDefault;
    }

    public Bank getBank() {
        return bank;
    }

    public int getRound() {
        return round;
    }

    public double getCapitalAtDefault() {
        return capitalAtDefault;
    }
}

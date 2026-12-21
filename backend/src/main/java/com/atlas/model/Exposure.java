package com.atlas.model;

public class Exposure {

    private Bank creditor;
    private Bank debtor;
    private double amount;
    private double recoveryRate;

    public Exposure(Bank creditor, Bank debtor, double amount, double recoveryRate) {
        this.creditor = creditor;
        this.debtor = debtor;
        this.amount = amount;
        this.recoveryRate = recoveryRate;
    }

    public Bank getCreditor() {
        return creditor;
    }

    public Bank getDebtor() {
        return debtor;
    }

    public double getAmount() {
        return amount;
    }

    public double getRecoveryRate() {
        return recoveryRate;
    }

    public double calculateLoss() {
        return amount * (1 - recoveryRate);
    }
}

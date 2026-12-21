package com.atlas.model;

public class Bank {

    private String name;
    private double capital;
    private double totalAssets;
    private boolean defaulted;

    public Bank(String name, double capital, double totalAssets) {
        this.name = name;
        this.capital = capital;
        this.totalAssets = totalAssets;
        this.defaulted = false;
    }

    public String getName() {
        return name;
    }

    public double getCapital() {
        return capital;
    }

    public double getTotalAssets() {
        return totalAssets;
    }

    public boolean isDefaulted() {
        return defaulted;
    }

    public void updateCapital(double newCapital) {
        this.capital = newCapital;

        if (this.capital <= 0) {
            this.defaulted = true;
        }
    }
}

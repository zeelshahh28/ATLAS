package com.atlas.network;

import com.atlas.model.Bank;
import com.atlas.model.Exposure;
import java.util.ArrayList;
import java.util.List;

public class BankingNetwork {

    private List<Bank> banks;
    private List<Exposure> exposures;

    public BankingNetwork() {
        this.banks = new ArrayList<>();
        this.exposures = new ArrayList<>();
    }

    public void addBank(Bank bank) {
        banks.add(bank);
    }

    public void addExposure(Exposure exposure) {
        exposures.add(exposure);
    }

    public List<Bank> getBanks() {
        return banks;
    }

    public List<Exposure> getExposures() {
        return exposures;
    }
}

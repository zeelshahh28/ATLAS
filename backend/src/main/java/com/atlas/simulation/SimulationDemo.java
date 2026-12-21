package com.atlas.simulation;

import com.atlas.model.Bank;
import com.atlas.model.Exposure;
import com.atlas.model.SimulationResult;
import com.atlas.network.BankingNetwork;

public class SimulationDemo {

    public static void main(String[] args) {

        // Create five banks
        Bank bankA = new Bank("Bank A", 120, 1000);
        Bank bankB = new Bank("Bank B", 40, 800);
        Bank bankC = new Bank("Bank C", 30, 1200);
        Bank bankD = new Bank("Bank D", 80, 600);
        Bank bankE = new Bank("Bank E", 20, 900);

        // Create banking network
        BankingNetwork network = new BankingNetwork();

        network.addBank(bankA);
        network.addBank(bankB);
        network.addBank(bankC);
        network.addBank(bankD);
        network.addBank(bankE);

        // Define financial exposures
        network.addExposure(new Exposure(bankB, bankA, 100, 0.5));
        network.addExposure(new Exposure(bankC, bankB, 80, 0.5));
        network.addExposure(new Exposure(bankD, bankA, 40, 0.5));
        network.addExposure(new Exposure(bankE, bankC, 60, 0.5));

        // Display initial capital
        System.out.println("=== ATLAS FINANCIAL CONTAGION SIMULATION ===");

        for (Bank bank : network.getBanks()) {
            System.out.println(bank.getName()
                    + " | Initial Capital: " + bank.getCapital() + "M");
        }

        // Run simulation
        ContagionSimulator simulator = new ContagionSimulator();

        SimulationResult result = simulator.simulate(network, bankA);

        // Display default events
        System.out.println("\n=== DEFAULT EVENTS ===");

        for (var event : result.getDefaultEvents()) {
            System.out.println("Round " + event.getRound()
                    + " | " + event.getBank().getName()
                    + " | Capital: " + event.getCapitalAtDefault() + "M");
        }

        // Display final results
        System.out.println("\nTotal Defaults: " + result.getTotalDefaults());

        System.out.println("\n=== FINAL BANK CAPITAL ===");

        for (Bank bank : network.getBanks()) {
            System.out.println(bank.getName()
                    + " | Capital: " + bank.getCapital() + "M"
                    + " | Defaulted: " + bank.isDefaulted());
        }
    }
}

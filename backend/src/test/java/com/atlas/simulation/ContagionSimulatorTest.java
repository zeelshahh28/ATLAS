package com.atlas.simulation;

import com.atlas.model.Bank;
import com.atlas.model.Exposure;
import com.atlas.model.SimulationResult;
import com.atlas.network.BankingNetwork;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContagionSimulatorTest {

    @Test
    void testFinancialContagion() {

        Bank bankA = new Bank("Bank A", 40, 500);
        Bank bankB = new Bank("Bank B", 50, 600);
        Bank bankC = new Bank("Bank C", 20, 400);

        BankingNetwork network = new BankingNetwork();

        network.addBank(bankA);
        network.addBank(bankB);
        network.addBank(bankC);

        network.addExposure(new Exposure(bankA, bankB, 100, 0.5));
        network.addExposure(new Exposure(bankC, bankA, 60, 0.5));

        ContagionSimulator simulator = new ContagionSimulator();

        SimulationResult result = simulator.simulate(network, bankB);

        assertEquals(3, result.getTotalDefaults());
        assertTrue(bankA.isDefaulted());
        assertTrue(bankB.isDefaulted());
        assertTrue(bankC.isDefaulted());
    }
}

package com.atlas.simulation;

import com.atlas.model.Bank;
import com.atlas.model.Exposure;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExposureTest {

    @Test
    void testCalculateLoss() {

        Bank bankA = new Bank("Bank A", 100, 1000);
        Bank bankB = new Bank("Bank B", 80, 800);

        Exposure exposure = new Exposure(bankA, bankB, 100, 0.4);

        double loss = exposure.calculateLoss();

        assertEquals(60.0, loss);
    }
}

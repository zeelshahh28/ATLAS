package com.atlas.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    void testCapitalUpdate() {

        Bank bank = new Bank("Bank A", 100, 1000);

        bank.updateCapital(50);

        assertEquals(50, bank.getCapital());
        assertFalse(bank.isDefaulted());
    }

    @Test
    void testBankDefault() {

        Bank bank = new Bank("Bank B", 100, 800);

        bank.updateCapital(-10);

        assertEquals(-10, bank.getCapital());
        assertTrue(bank.isDefaulted());
    }
}

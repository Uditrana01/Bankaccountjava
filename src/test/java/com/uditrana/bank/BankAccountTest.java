package com.uditrana.bank;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    @Test
    public void depositAndWithdraw() {
        BankAccount a = new BankAccount();
        a.deposit(new BigDecimal("100.00"));
        assertEquals(new BigDecimal("100.00"), a.getBalance());

        boolean ok = a.withdraw(new BigDecimal("25.00"));
        assertTrue(ok);
        assertEquals(new BigDecimal("75.00"), a.getBalance());

        boolean fail = a.withdraw(new BigDecimal("1000.00"));
        assertFalse(fail);
        assertEquals(new BigDecimal("75.00"), a.getBalance());
    }
}

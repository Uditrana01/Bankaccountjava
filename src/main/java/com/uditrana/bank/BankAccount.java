package com.uditrana.bank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Simple thread-safe bank account using BigDecimal for monetary values.
 */
public class BankAccount {
    protected BigDecimal balance = BigDecimal.ZERO;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount() {
    }

    public BigDecimal getBalance() {
        lock.lock();
        try {
            return balance.setScale(2, RoundingMode.HALF_EVEN);
        } finally {
            lock.unlock();
        }
    }

    public void deposit(BigDecimal amount) {
        if (amount == null) throw new IllegalArgumentException("amount required");
        if (amount.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("amount must be non-negative");
        lock.lock();
        try {
            balance = balance.add(amount);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Attempt to withdraw amount. Returns true on success, false if insufficient funds.
     */
    public boolean withdraw(BigDecimal amount) {
        if (amount == null) throw new IllegalArgumentException("amount required");
        if (amount.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("amount must be non-negative");
        lock.lock();
        try {
            if (balance.compareTo(amount) >= 0) {
                balance = balance.subtract(amount);
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }
}

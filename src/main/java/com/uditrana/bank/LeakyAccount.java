package com.uditrana.bank;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

/**
 * Bank account that "leaks" balance over time at a fixed rate (currency units per second).
 * The leak is applied lazily on access (getBalance, deposit, withdraw).
 */
public class LeakyAccount extends BankAccount {
    private final BigDecimal leakRatePerSecond;
    private Instant lastUpdated;
    private final Clock clock;
    private final Object leakLock = new Object();

    /**
     * Production constructor using system clock.
     */
    public LeakyAccount(BigDecimal leakRatePerSecond) {
        this(leakRatePerSecond, Clock.systemUTC());
    }

    /**
     * Testable constructor that accepts a Clock.
     */
    public LeakyAccount(BigDecimal leakRatePerSecond, Clock clock) {
        if (leakRatePerSecond == null) throw new IllegalArgumentException("leakRatePerSecond required");
        if (leakRatePerSecond.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("leak rate must be non-negative");
        this.leakRatePerSecond = leakRatePerSecond;
        this.clock = clock;
        this.lastUpdated = clock.instant();
    }

    private void applyLeak() {
        synchronized (leakLock) {
            Instant now = clock.instant();
            double elapsedSeconds = Duration.between(lastUpdated, now).toMillis() / 1000.0;
            if (elapsedSeconds <= 0) {
                lastUpdated = now;
                return;
            }
            // decrement = leakRatePerSecond * elapsedSeconds
            BigDecimal decrement = leakRatePerSecond.multiply(BigDecimal.valueOf(elapsedSeconds));
            // update inherited balance field with leak applied
            if (balance.compareTo(decrement) <= 0) {
                balance = BigDecimal.ZERO;
            } else {
                balance = balance.subtract(decrement);
            }
            lastUpdated = now;
        }
    }

    @Override
    public BigDecimal getBalance() {
        applyLeak();
        return super.getBalance();
    }

    @Override
    public void deposit(BigDecimal amount) {
        applyLeak();
        super.deposit(amount);
    }

    @Override
    public boolean withdraw(BigDecimal amount) {
        applyLeak();
        return super.withdraw(amount);
    }
}

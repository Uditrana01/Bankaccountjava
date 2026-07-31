package com.uditrana.bank;

import java.math.BigDecimal;

/**
 * Minimal CLI demo for the leaky account.
 */
public class Main {
    public static void main(String[] args) throws Exception {
        LeakyAccount account = new LeakyAccount(new BigDecimal("1.5")); // 1.5 currency units per second
        account.deposit(new BigDecimal("100.00"));
        System.out.println("Deposited 100.00");
        System.out.println("Balance: " + account.getBalance());
        System.out.println("Sleeping for 3 seconds to let leak apply...");
        Thread.sleep(3000);
        System.out.println("Balance after 3s: " + account.getBalance());

        System.out.println("Withdrawing 10.00");
        boolean ok = account.withdraw(new BigDecimal("10.00"));
        System.out.println("Withdraw success: " + ok + ", balance: " + account.getBalance());
    }
}

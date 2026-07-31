# Leaky Bank Account (Java)

This repository contains a small Java example implementing a "leaky" bank account: a BankAccount with a LeakyAccount subclass that reduces the balance over time (a lazy, timestamp-based leak).

Build
- mvn clean package

Run the demo
- mvn package
- java -cp target/bankaccount-1.0-SNAPSHOT.jar com.uditrana.bank.Main

Run tests
- mvn test

Design
- BankAccount: thread-safe basic account operations using BigDecimal.
- LeakyAccount: extends BankAccount and applies a time-based leak (currency per second). The leak is applied lazily on account access (no background threads).


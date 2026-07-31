package com.uditrana.bank;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.*;

public class LeakyAccountTest {

    static class TestClock extends Clock {
        private Instant instant;
        private final ZoneOffset zone = ZoneOffset.UTC;

        TestClock(Instant start) {
            this.instant = start;
        }

        void advanceSeconds(long s) {
            instant = instant.plusSeconds(s);
        }

        @Override
        public ZoneOffset getZone() {
            return zone;
        }

        @Override
        public Clock withZone(java.time.ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return instant;
        }
    }

    @Test
    public void leakOverTime() {
        Instant start = Instant.parse("2026-01-01T00:00:00Z");
        TestClock clock = new TestClock(start);
        LeakyAccount a = new LeakyAccount(new BigDecimal("1.00"), clock); // 1 unit/sec
        a.deposit(new BigDecimal("10.00"));

        // advance 5 seconds => 5 units leaked
        clock.advanceSeconds(5);
        assertEquals(new BigDecimal("5.00"), a.getBalance());
    }

    @Test
    public void leakDoesNotGoNegative() {
        Instant start = Instant.parse("2026-01-01T00:00:00Z");
        TestClock clock = new TestClock(start);
        LeakyAccount a = new LeakyAccount(new BigDecimal("2.00"), clock); // 2 units/sec
        a.deposit(new BigDecimal("3.00"));

        clock.advanceSeconds(5); // 10 units leaked
        assertEquals(new BigDecimal("0.00"), a.getBalance());
    }
}

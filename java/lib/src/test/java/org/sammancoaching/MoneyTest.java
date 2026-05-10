package org.sammancoaching;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoneyTest {

    @Test
    void testFactoryMethod() {
        Money money = Money.parse("EUR 12.34");

        assertEquals(Money.Currency.EUR, money.currency());
        assertEquals(new BigDecimal("12.34"), money.amount());
    }

    @Test
    void testFactoryMethod2() {
        Money money = Money.parse("$12.34");

        assertEquals(Money.Currency.USD, money.currency());
        assertEquals(new BigDecimal("12.34"), money.amount());
    }

    @Test
    void shouldAddCorrectly() {
        Money result = Money.parse("EUR 10.00").add(Money.parse("EUR 2.50"));

        assertEquals(Money.parse("EUR 12.50"), result);
    }

    @Test
    void shouldSubtractCorrectly() {
        Money result = Money.parse("$10.00").subtract(Money.parse("$2.50"));

        assertEquals(Money.parse("$7.50"), result);
    }

    @Test
    void minusThingy() {
        Money result = Money.parse("$2.50").subtract(Money.parse("$10.00"));

        assertEquals(Money.parse("$-7.50"), result);
    }

    @Test
    void nope() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Money.parse("EUR 10.00").add(Money.parse("$2.50"))
        );
    }

    @Test
    void noooo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Money.parse("$10.00").subtract(Money.parse("EUR 2.50"))
        );
    }

    @Test
    void badInputIsBadIguess() {
        assertThrows(IllegalArgumentException.class, () -> Money.parse("GBP 10.00"));
    }
}

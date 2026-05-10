package org.sammancoaching;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Money {
    private static final Pattern AMOUNT_PATTERN = Pattern.compile("[+-]?\\d+(?:\\.\\d{1,2})?");

    private final Currency currency;
    private final BigDecimal amount;

    private Money(Currency currency, BigDecimal amount) {
        this.currency = Objects.requireNonNull(currency, "currency");
        this.amount = amount.setScale(2, RoundingMode.UNNECESSARY);
    }

    public static Money of(Currency currency, BigDecimal amount) {
        return new Money(currency, Objects.requireNonNull(amount, "amount"));
    }

    public static Money parse(String text) {
        Objects.requireNonNull(text, "text");
        String trimmed = text.trim();

        if (trimmed.startsWith("$")) {
            return parseAmount(Currency.USD, trimmed.substring(1));
        }

        if (trimmed.startsWith("EUR")) {
            return parseAmount(Currency.EUR, trimmed.substring(3));
        }

        throw new IllegalArgumentException("Money must start with EUR or $");
    }

    public Money add(Money other) {
        requireSameCurrency(other);
        return new Money(currency, amount.add(other.amount));
    }

    public Money subtract(Money other) {
        requireSameCurrency(other);
        return new Money(currency, amount.subtract(other.amount));
    }

    public Currency currency() {
        return currency;
    }

    public BigDecimal amount() {
        return amount;
    }

    private static Money parseAmount(Currency currency, String amountText) {
        String trimmedAmount = amountText.trim();
        Matcher matcher = AMOUNT_PATTERN.matcher(trimmedAmount);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid money amount: " + amountText);
        }
        return new Money(currency, new BigDecimal(trimmedAmount));
    }

    private void requireSameCurrency(Money other) {
        Objects.requireNonNull(other, "other");
        if (currency != other.currency) {
            throw new IllegalArgumentException("Cannot combine " + currency + " with " + other.currency);
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Money money)) {
            return false;
        }
        return currency == money.currency && amount.equals(money.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, amount);
    }

    @Override
    public String toString() {
        return currency == Currency.USD ? "$" + amount : "EUR " + amount;
    }

    public enum Currency {
        EUR,
        USD
    }
}

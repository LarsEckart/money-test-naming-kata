using System.Globalization;
using System.Text.RegularExpressions;

namespace MoneyTestNamingKata;

public sealed record Money(Currency Currency, decimal Amount)
{
    private static readonly Regex AmountPattern = new(@"^[+-]?\d+(?:\.\d{1,2})?$", RegexOptions.Compiled);

    public static Money Parse(string text)
    {
        ArgumentNullException.ThrowIfNull(text);

        var trimmed = text.Trim();

        if (trimmed.StartsWith("$", StringComparison.Ordinal))
        {
            return ParseAmount(Currency.Usd, trimmed[1..]);
        }

        if (trimmed.StartsWith("EUR", StringComparison.Ordinal))
        {
            return ParseAmount(Currency.Eur, trimmed[3..]);
        }

        throw new FormatException("Money must start with EUR or $");
    }

    public Money Add(Money other)
    {
        EnsureSameCurrency(other);
        return this with { Amount = Amount + other.Amount };
    }

    public Money Subtract(Money other)
    {
        EnsureSameCurrency(other);
        return this with { Amount = Amount - other.Amount };
    }

    public override string ToString()
    {
        return Currency == Currency.Usd
            ? $"${Amount:0.00}"
            : $"EUR {Amount:0.00}";
    }

    private static Money ParseAmount(Currency currency, string amountText)
    {
        var trimmedAmount = amountText.Trim();
        if (!AmountPattern.IsMatch(trimmedAmount))
        {
            throw new FormatException($"Invalid money amount: {amountText}");
        }

        var amount = decimal.Parse(trimmedAmount, CultureInfo.InvariantCulture);
        return new Money(currency, amount);
    }

    private void EnsureSameCurrency(Money other)
    {
        ArgumentNullException.ThrowIfNull(other);

        if (Currency != other.Currency)
        {
            throw new InvalidOperationException($"Cannot combine {Currency} with {other.Currency}");
        }
    }
}

public enum Currency
{
    Eur,
    Usd
}

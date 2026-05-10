namespace MoneyTestNamingKata.Tests;

public class MoneyTest
{
    [Fact]
    public void testFactoryMethod()
    {
        var money = Money.Parse("EUR 12.34");

        Assert.Equal(Currency.Eur, money.Currency);
        Assert.Equal(12.34m, money.Amount);
    }

    [Fact]
    public void testFactoryMethod2()
    {
        var money = Money.Parse("$12.34");

        Assert.Equal(Currency.Usd, money.Currency);
        Assert.Equal(12.34m, money.Amount);
    }

    [Fact]
    public void shouldAddCorrectly()
    {
        var result = Money.Parse("EUR 10.00").Add(Money.Parse("EUR 2.50"));

        Assert.Equal(Money.Parse("EUR 12.50"), result);
    }

    [Fact]
    public void shouldSubtractCorrectly()
    {
        var result = Money.Parse("$10.00").Subtract(Money.Parse("$2.50"));

        Assert.Equal(Money.Parse("$7.50"), result);
    }

    [Fact]
    public void minusThingy()
    {
        var result = Money.Parse("$2.50").Subtract(Money.Parse("$10.00"));

        Assert.Equal(Money.Parse("$-7.50"), result);
    }

    [Fact]
    public void nope()
    {
        Assert.Throws<InvalidOperationException>(() => Money.Parse("EUR 10.00").Add(Money.Parse("$2.50")));
    }

    [Fact]
    public void noooo()
    {
        Assert.Throws<InvalidOperationException>(() => Money.Parse("$10.00").Subtract(Money.Parse("EUR 2.50")));
    }

    [Fact]
    public void badInputIsBadIguess()
    {
        Assert.Throws<FormatException>(() => Money.Parse("GBP 10.00"));
    }
}

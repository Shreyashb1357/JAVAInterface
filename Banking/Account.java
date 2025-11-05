package Banking;

public abstract class Account
{
    long id;

    protected double balance;

    public long id()
    {
        return id;
    }

    public double balance()
    {
        return balance;
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount) throws InsufficientFund;

    public final void transfer(double amount , Account that) throws InsufficientFund 
    {
        if (this == that)
            throw new IllegalTransferFund();
        this.withdraw(amount);
        that.deposit(amount);
    }
}
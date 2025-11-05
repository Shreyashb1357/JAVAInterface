package Banking;

final class CurrentAccount extends Account
{
    public void deposit(double amount)
    {
        if(balance < 0)
            amount -= 500;
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFund
    {
        balance -= amount;
    }
}
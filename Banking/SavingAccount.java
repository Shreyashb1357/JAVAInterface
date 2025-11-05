package Banking;

class SavingAccount extends Account implements Profitable
{
    static final double MIN_BAL = 5000;
    
    SavingAccount()
    {
        balance = MIN_BAL;
    }

    public void deposit(double amount)
    {
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFund
    {
        if (balance - amount < MIN_BAL)
            throw new InsufficientFund();
        balance -= amount;
    }

    public double interest(int months) 
    {
        double rate = balance < 5 * MIN_BAL ? 3 : 4;
        return balance * months * rate / 1200;
    }

}
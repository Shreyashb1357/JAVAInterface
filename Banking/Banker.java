package Banking;

public class Banker
 {
    private static long nid = System.currentTimeMillis() % 1000000;

    public static Account openCurrentAcc()
    {
        var acc = new CurrentAccount();
        acc.id = ++nid + 10000000;
        return acc;
    }

    public static Account openSavingAcc()
    {
        var acc = new SavingAccount();
        acc.id = ++nid + 20000000;
        return acc;
    }

    private Banker() {}
 }
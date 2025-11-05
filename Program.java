import Banking.*;

public class Program
{



    public static void main(String[] args)
    {
        Account Shreyash = Banker.openCurrentAcc();
        Shreyash.deposit(15000);
        Account Swaraj = Banker.openSavingAcc();
        Swaraj.deposit(20000);
        Account Pranav = Banker.openCurrentAcc();
        Pranav.deposit(25000);

        System.out.printf("Jill's Account ID is %d and Balance is %.2f%n", Shreyash.id(), Shreyash.balance());
        System.out.printf("Jack's Account ID is %d and Balance is %.2f%n", Swaraj.id(), Swaraj.balance());
        System.out.printf("John's Account ID is %d and Balance is %.2f%n", Pranav.id(), Pranav.balance());
        System.out.println("-----------------------------------------------");

        




    }
}
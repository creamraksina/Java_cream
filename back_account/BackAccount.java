package back_account;

public class BackAccount
{
    public double balance = 100;

    public void withdraw (double amount)
    {
        balance = balance - amount;
    }

}
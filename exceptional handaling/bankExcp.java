// Custom checked exception
 class InsufficientBalanceException extends Exception 
 {
    public InsufficientBalanceException(String mgs) 
    {
        super(mgs);
    }
}

 class BankAccount 
{
    private double balance;

    public BankAccount(double initialBalance) 
    {
        if (initialBalance < 0)
         {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
    }

    public void deposit(double amount) 
    {
        if (amount <= 0)
         {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) throws InsufficientBalanceException 
    {
        if (amount <= 0)
         {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }

        if (amount > balance)
         {
            throw new InsufficientBalanceException("Withdrawal failed: Insufficient balance.");
        }

        balance -= amount;
        System.out.println("Withdrew: " + amount);
    }

    public double getBalance()
     {
        return balance;
    }
}
public class bankExcp
{
    public static void main(String arg[])
    {
        BankAccount account=new BankAccount(5000);
        try
        {
            account.deposit(2000);
            account.withdraw(3000);
            account.withdraw(6000);
        } 
        catch(InsufficientBalanceException e)
        {
            System.out.println("Exception: "+e.getMessage());
        }

    }
}

class NegativeAmountException extends RuntimeException
 {
    public NegativeAmountException(String msg) 
    {
        super(msg);
    }
}
 class Bank 
{
    private double balance = 1000;

    public void deposit(double amount) 
    {
        if (amount < 0) 
        {
            throw new NegativeAmountException("Deposit amount cannot be negative!");
        }
        balance += amount;
        System.out.println("Balance after deposit: " + balance);
    }

    public static void main(String[] args) 
    {
        Bank b = new Bank();
        b.deposit(500);   // valid
        b.deposit(-100);  // throws custom runtime exception
    }
}

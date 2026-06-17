import java.util.Scanner;

class BankAccount 
{
    private String accountHolder;
    private int accountNumber;
    private double balance;
    BankAccount( String accountHolder, int accountNumber,double balance)
    {
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }


  
    
    //update all details
    void update( String accountHolder, int accountNumber,double balance)
    {
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    // Setter methods
    public void setAccountHolder(String name)
     {
        this.accountHolder = name;
    }

    public void setAccountNumber(int number)
     {
        this.accountNumber = number;
    }

    public void setBalance(double amount)
     {
        if (amount >= 0) 
        {
            this.balance = amount;
        } else {
            System.out.println("Initial balance cannot be negative.");
        }
    }

    // Getter methods
    public String getAccountHolder() 
    {
        return accountHolder;
    }

    public int getAccountNumber()
     {
        return accountNumber;
    }

    public double getBalance()
     {
        return balance;
    }

       // Display method
    public void display()
     {
        System.out.println("Account Holder: " + getAccountHolder());
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Current Balance: " + getBalance());
    }

    // Deposit method
    public void deposit(double amount) 
    {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdraw amount or insufficient balance.");
        }
    }

   
}
class testBank
{
    public static void main (String arg[])
    {
         BankAccount b1=new BankAccount("amit",1001,5000.0);
    b1.display();


    //deposit 2000
    b1.deposit(2000);
    b1.display();


    //withdraw 1500
    b1.withdraw(1500);
    b1.display();


    //using setter to changing name
    b1.setAccountHolder("ram babu");
    System.out.println("the new accountHolder name : "+ b1.getAccountHolder());
    }
   
    
}






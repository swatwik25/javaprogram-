import java.util.Scanner;

class Test 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of m: ");
        int m = sc.nextInt();

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        for (int i = m; i <= n; i++) 
        {
            System.out.println("Factorial of " + i + " is: " + factorial(i));
        }
    }

    static int factorial(int num) 
    {
        int fact = 1;
        for (int i = 1; i <= num; i++) 
        {
            fact *= i;
        }
        return fact;
    }
}


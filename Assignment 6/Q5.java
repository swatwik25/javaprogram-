import java.util.Scanner;

class Test 
{

    
    public static int collatzLength(int n) 
    {
        int count = 0;

        while (n != 1) 
        {
            if (n % 2 == 0) 
            {
                n = n / 2;        // if n is even
            } 
            else 
            { 
                n = 3 * n + 1;    // if n is odd
            }

            count++;              // count each step
        }

        return count;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int result = collatzLength(n);

        System.out.println("Collatz length: " + result);
    }
}

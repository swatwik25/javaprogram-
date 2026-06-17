import java.util.Scanner;

class Test
{

    public static int largestDigit(int n) 
    {
        n = Math.abs(n);
        int largest = 0;

        while (n > 0) 
        {
            int digit = n % 10;
            if (digit > largest) 
            {
                largest = digit;
            }
            n = n / 10;
        }

        return largest;
    }

    public static void main(String[] args)   
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        System.out.println("Largest digit = " + largestDigit(n));

    }
}

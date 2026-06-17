import java.util.Scanner;
class Test 
{

  
    public static int sDivisors(int num) 
    {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) 
        {
            if (num % i == 0) 
            {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int m = sc.nextInt();

        System.out.print("Enter second number: ");
        int n = sc.nextInt();

        double ratio1 = (double) sDivisors(m) / m;
        double ratio2 = (double) sDivisors(n) / n;

        if (ratio1 == ratio2) 
        {
            System.out.println(m + " and " + n + " are a Friendly Pair");
        } 
        else 
        {
            System.out.println(m + " and " + n + " are NOT a Friendly Pair");
        }

    }
}

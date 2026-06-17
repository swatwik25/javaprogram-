import java.util.Scanner;

class Test 
{
     static int factorial(int n) 
    {
        int f = 1;
        for (int i = 1; i <= n; i++)
            f *= i;
        return f;
    }


    public static void main(String[] args) 

    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x (in radians): ");
        double x = sc.nextDouble();

        double sum = 0, term;
        int i = 1;
        double error = 1e-6;

        do 
        {
            term = Math.pow(-1, i - 1) * Math.pow(x, 2 * i - 1) / factorial(2 * i - 1);
            sum += term;
            i++;
        } while (Math.abs(term) > error);

        System.out.println("Sin(" + x + ") = " + sum);
        

    }

}

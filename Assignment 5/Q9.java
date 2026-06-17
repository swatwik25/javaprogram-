
//Write the Java Program to find the sum of the following series. 
//Sample run 1:  
//Enter n: 5 
//Sum = 2.009523809523809 





import java.util.Scanner;
class Test
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        double sum = 0.0;
        for (int i = 1; i <= n; i++) 
        {
            double term = (double)(2 * i) / (2 * i - 1);

            if (i % 2 == 0) 
            {
                sum -= term;   
            } 
            else
            {
                sum += term;   
            }
        }

        
        System.out.println("Sum = " + sum);

      
    }
}

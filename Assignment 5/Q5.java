//Write a Java Program to input a number n, and find the sum of the following series: 
//1 +(1+2) + (1+2+3) + ⋯ + (1+2+3+…+n) 
 
//The program should display the final total sum of the entire series. 


import java.util.Scanner;

 class Test
  {
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        int totalSum = 0;
        for (int i = 1; i <= n; i++) 
        {
            int termSum = 0;
            for (int j = 1; j <= i; j++) 
            {
                termSum += j;
            }

            totalSum += termSum;
        }
        System.out.println("Sum of the series is: " + totalSum);
    }
}



//Write a Java Program that takes an integer n as input from the user and calculate the 
//sum of the following series: 
//Assume sum as of double type. 

import java.util.Scanner;
class Test
{ 
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        double sum = 0.0;
        for (int i = 1; i <= n; i++) 
        {
            sum += 1.0 / (i * i);
        }

       
        System.out.println("Sum of the series is: " + sum);

    }
}


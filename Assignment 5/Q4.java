//A divisor of a number is any positive integer that divides the number exactly, 
//including 1 and the number itself. 
 
//Write a Java program that accepts two integers, n1 and n2, and finds the number 
//between n1 and n2 (inclusive) that has the highest number of divisors. 
 
import java.util.Scanner;
class Test
{
	static int countdivisor(int num)
	{
		System.out.println("the divisors of "+num+" are:");
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				System.out.println(i);
				count+=1;
			}
			
		}
		System.out.println("The number of divisor of "+num+" is "+count);
			return count;
	}
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first number :");
		int num1=sc.nextInt();
		System.out.println("Enter the second number :");
		int num2=sc.nextInt();
		int x=countdivisor(num1);
		int y=countdivisor(num2);
		if(x>y)
			System.out.println("the number of divisors of first number is greater then second number :");
		else if(y>x)
			System.out.println("the number of divisors of second number is greater then first  number :");
		else
			System.out.println("the number of divisors are same of both the numbers :");
	}
		
}
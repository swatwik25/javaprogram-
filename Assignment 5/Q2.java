//Amicable numbers are pair of numbers each of whose divisors are added to give the 
//other number.  
 
 import java.util.Scanner;
 class Test
 {
 	static int sod(int num)
 	{
 		System.out.println("the divisior of the number"+num+" is: ");
 		int sum=0;
 		for (int i=1;i<=num;i++)
 		{
 			if(num%i==0)
 			{
 				System.out.println(i);
 				sum+=i;
 			}
 		}
 		return sum;
 	}
 	public static void main(String []args)
 	{
 		Scanner sc=new Scanner(System.in);
 		System.out.println("Enter the first number : ");
 		int num1=sc.nextInt();
 		System.out.println("Enter the Second number : ");
 		int num2=sc.nextInt();
 		int x= sod(num1);
 		int y=sod(num2);
 		if(x==y)
 		{
 			System.out.println("the number is an amicable number");
 		}
 		else
 		{
 			System.out.println("the number is not an amicable number");
 		}
 	}
 }

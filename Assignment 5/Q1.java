//WAP to check whether a number is twisted prime or not.  
//Twisted prime is a number if the number and its reverse both are prime then it is called 
//twisted prime.  
//Sample run 1: Enter a number: 97 97 is twisted prime. Sample run 2: 43 43 is not a 


import java.util.Scanner;
class Test
{
	 public static void prime(int num)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("checking the given number is prime or not....");
		System.out.println(".........");
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i ==0)
			{
				count+=1;
			}
		}
		if(count==2)
			System.out.println("the number is prime number");
		else
			System.out.println("the number is not prime number");
	}

	static int rev(int num)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("giving the reverse of the number....");
		System.out.println(".........");
		int r=0;
		int x=num;
		while(x>0)
		{
			int digit=x%10;
			r=r*10+digit;
			x=x/10;
		}
		System.out.println("the reverse of the number is : "+r);
		return r;
	}

	static void twistedprime(int reverse)
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("checking the twisted prime of the number....");
		System.out.println(".........");
		int count=0;
		for(int i=1;i<=reverse;i++)
		{
			if(reverse%i==0)
			{
				count+=1;
			}
		}
		if(count==2)
			System.out.println("the reverse of the number is also prime number :)");
		else
			System.out.println("the reverse of the number is not prime number :(");
	}

	public static void main(String[]args)
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a number whose \n 1.prime\n2.reverse\n3.twised prime..   you want");
		int num= sc.nextInt();
		prime(num);
		int reverse =rev(num);
		twistedprime(reverse);
	}
}
//A Strong number is a number in which the sum of the factorials of its digits is equal 
//to the number itself. 


import java.util.Scanner;
class Test
{
	static void strong(int num)
	{
		System.out.println("Cheching wether the numbner is amstrong number or not....");
		int sf=0;
		for(int i=num;i>=1;i--)
		{
			sf+=i;
		}
		if (sf==num)
		{
			System.out.println(num+" is a strong number..:)");
		}
		else
		{
			System.out.println(num+" is a not strong number..:)");
		}
	}
	public static void main(String[]args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a number to check weather the number is a strong number or not::");
		int num=sc.nextInt();
		strong(num);
		
	}
}
// ''''''''check the num is sd dd td or od''''''''''


import java.util.Scanner;
class swat
{
	public static void main(String stw[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int num=sc.nextInt();
		if (num<10)
		{
			System.out.println("the number is single digit");
		}
		else if (num<100)
		{
			System.out.println("the number is double digit");
		}
		else if (num<1000)
		{
			System.out.println("the number is triple digit");
		}
		else 
			System.out.println("the number is other digit");
	}
}

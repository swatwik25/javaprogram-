import java.util.Scanner;
class swat
{
	public static void main(String arg[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first number");
		int n1=sc.nextInt();
		System.out.println("enter second number");
		int n2=sc.nextInt();
		if(n1==n2)
		{
			System.out.println("Both same :)");

		}
		else if(n1>n2)
		{
			System.out.println("1st is greater than 2nd :)");
		}
		else 
		{
			System.out.println("2nd is greater than 1st :)");
		}

	}
}
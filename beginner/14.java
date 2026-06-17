import java.util.Scanner;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the age");
		int age=sc.nextInt();
		String A;
		A=age>=18?"eligible to vote":"not eligible to vote";
		System.out.println(A);
	}
}	
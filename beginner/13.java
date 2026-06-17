import java.util.Scanner;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("The age of the person :");
		int age=sc.nextInt();
		if (age>=18)
			System.out.println("The person is eligibke to vote :");
		else 
			System.out.println("The preson is not eligible to vote :");
	}
}	

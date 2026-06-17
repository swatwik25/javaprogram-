import java.util.Scanner;
class Test
{
	public static void main(String arg[])
	{
		try(Scanner sc=new Scanner(System.in))
		{
			System.out.println("enter a number");
			int num = sc.nextInt();
			System.out.println("you entered:"+num);
		}
		catch(Exception e)
		{
			System.out.println("caught Exception: "+e);
		}
	}
}
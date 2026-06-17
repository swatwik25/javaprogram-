import java.util.Scanner;
class Test
{
	public static void main (String arg[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a number");
		int num=sc.nextInt();
		if(num>=0)
			System.out.println("+ve");
		else 
		{
			System.out.println("-ve");
		}
	}
}
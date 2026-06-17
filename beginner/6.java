import java.util.Scanner;
class Test
{
	public static void main(String stw[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a integer");
		char ch=sc.next().charAt(0);
		int num=(ch-48)+45;
		System.out.println(num);


	}
}
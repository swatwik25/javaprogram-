import java.util.Scanner;
class swat
{
	static void check(int a)
	{
	if(a%2==0)
	{
	System.out.println("even number");	
	}
	else 
		System.out.println("odd number");	
     }
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		check(n);
		
	}
}                                                         
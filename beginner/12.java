import java.util.Scanner;
class swat

{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a charcarter");
		char ch=sc.next().charAt(0);
		if(ch>='A')
		{
			if(ch<='Z')
			{
				System.out.println("uppercase");
			}
            else 
            	System.out.println("lowercase");

		}


	}
}
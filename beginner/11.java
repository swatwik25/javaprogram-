import java.util.Scanner;
class swat

{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a charcarter :");
		char ch=sc.next().charAt(0);
		if((ch>='A'&& ch<='Z')||(ch>='a'&& ch<='z'))
		{
			System.out.println("Alphabet: ");
			if(ch>='A'&& ch<='Z')
			{
				System.out.println("    (Uppercase)");
			}
            else 
            	System.out.println("    (Lowercase)");

		}
		else 
			System.out.println("Not Alphabet");


	}
}
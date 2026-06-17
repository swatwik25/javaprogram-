import java.util.Scanner;
class Test

{
	public static void main(String stw[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a uppercase charecter");
		char ch=sc.next().charAt(0);
		if (ch>='A'&& ch<='Z')
			{
				char sh=(char)(ch+32);
		   System.out.println(sh);
		    }
		else 
			System.out.println("invalid character");
	}
}

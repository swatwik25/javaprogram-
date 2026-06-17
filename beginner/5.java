import java.util.Scanner;
class Test
{
	public static void main(String stw[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a lower charecter");
		char ch=sc.next().charAt(0);
		if (ch>='a'&& ch<='z')
			ch=(char)(ch-32);
		System.out.println(ch);
	}
}
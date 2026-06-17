import java.util.Scanner;
class Test
{
	public static int count(String str,char ch)
	{
		int count=0;
		for (int i=0;i< str.length();i++)
		{
			if(ch==str.charAt(i))
			{
				count++;
			}
		}
		return count;
	}
	public static void main(String []args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a String :");
		String str=sc.nextLine();
		System.out.println("enter a Character to find its occurance :");
		char ch=sc.next().charAt(0);
		int result=count(str,ch);
		System.out.println("The Character "+ch+" present "+result+" times in the String "+str);
	}
}
import java.util.*;
class Test
{
	static int countchar(String str, char ch)
	{
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==ch)
			{
				count++;
			}
		}
		return count;
	}
	public static void main(String []arg)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string :");
		String str=sc.nextInt();
		System.out.println( "Enter a character to search its occurance :");
		char ch =sc.next().charAt(0);
		int 
	}
}
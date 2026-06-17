import java.util.*;
class Test
{
	static void convertoppsite(StringBuffer str)
	{
      int len=str.length();
      for(int i=0;i<len;i++)
      {
      	char c=str.charAt(i);
      	if(Character.isLowerCase(c))
      	{
      		str.setCharAt(i,Character.toUpperCase(c));
      	}
      	else
      	{
      		str.setCharAt(i,Character.toLowerCase(c));
      	}

      }
      System.out.println(str);

	}
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter the String")
		String n=sc.nextLine();
		StringBuffer str = new StringBuffer(n);
		convertoppsite(str);
	}
}
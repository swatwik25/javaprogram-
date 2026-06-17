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
                  char toUpperCase=(char)(c-32);
                str.setCharAt(i,toUpperCase);
      	}
      	else
      	{
                  char toLowerCase=(char)(c+32);
      	    str.setCharAt(i,toLowerCase);
      	}

      }
      System.out.println(str);

	}
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String n=sc.nextLine();
		StringBuffer str= new StringBuffer(n);
		convertoppsite(str);
	}
}
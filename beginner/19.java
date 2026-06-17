
// to check the charchter is in uppercase lowercase digit or sy


import java.util.Scanner;
class swat
{
	public static void main (String arg[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a charcarter");
		char ch=sc.next().charAt(0);
			if(ch>='A'&& ch<='Z')
			{
				System.out.println("uppercase");
			}
            else if((ch>='a'&& ch<='z'))
            {
                System.out.println("lowercase");
            } 
            else if (ch>='0' && ch<='9')
        
                 System.out.println("is digit");

	
        
             else 
        	    System.out.println("is special symbol");


        }
}
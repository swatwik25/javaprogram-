import java.util.Scanner;
class Test
{
	public static void main(String []args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str=sc.nextLine();  //wecome to java
        int count=1;
        str=str.trim();
        char a = ' ';
        for (int i=0;i<str.length();i++)
        {
        	if(str.charAt(i)==a)
        	{
        		count++;
        	}
        }
        System.out.println("the total number of wordes in the String \""+str+"\" is "+count);
	}
}
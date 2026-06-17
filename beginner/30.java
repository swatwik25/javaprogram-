import java.util.Scanner;
class swat
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int no=sc.nextInt();
		switch(no%2)
		{
		    case 0:System.out.println("the no. is even");break;
            default :System.out.println("the no. is odd");
		}
	}
}
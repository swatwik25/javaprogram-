import java.util.Scanner;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		String correctuser="ram";
		String correctpass="sita";
		System.out.print("Enter username:"+" ");
		String user=sc.nextLine();
		System.out.println();
		System.out.print("Enter password:"+" ");
		String pass=sc.nextLine();
		System.out.println();
		if(user.equals(correctuser))
		{
             if(pass.equals(correctpass))
             {
             	System.out.println("Welcome ram");
             }
             else
             {
             	System.out.println("Invalid password");
             }
		}
		else 
		{
			System.out.println("Invalid user");
		}
	}
}
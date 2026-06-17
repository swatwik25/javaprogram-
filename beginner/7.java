import java.util.Scanner;
class Test
{
	public static void main(String stw[])
	{
		Scanner sc=new Scanner(System.in);
		int num=0;
		System.out.println("Enter the 1st digit :");
		int n1=sc.nextInt();
		System.out.println("Enter the 2nd digit :");
		int n2=sc.nextInt();
		System.out.println("Enter the 3rd digit :");
		int n3=sc.nextInt();
		num=n1*100+n2*10+n3;
		System.out.println("The number will be  : "+num);


	}
}
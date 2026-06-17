import java.util.Scanner;
class swat
{
	static void sical()
	{Scanner sc=new Scanner(System.in);
	System.out.println("enter priciple, rate,and time:");
	float p=sc.nextFloat();
	float r=sc.nextFloat();
	float t=sc.nextFloat();
	float si=(p*r*t)/100;
	System.out.println("the si ="+ si);
	}
	public static void main(String arg[])
	{
		sical();
		sical();
	}
}

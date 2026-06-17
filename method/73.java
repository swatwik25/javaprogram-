import java.util.Scanner;
class swat
{
	static float sical()
	{
		Scanner sc=new Scanner(System.in);
	    System.out.println("enter priciple, rate,and time:");
	    float p=sc.nextFloat();
	    float r=sc.nextFloat();
	    float t=sc.nextFloat();
	    float si=(p*r*t)/100;
	    return si;
	}
	public static void main(String arg[])
	{
		float s=sical();

		System.out.println("the si ="+ s);
	}
}

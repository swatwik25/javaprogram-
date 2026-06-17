import java.util.Scanner;
class swat
{
	static void sical(double p,double r,double t)
	{
	double s=(p*r*t)/100;
	System.out.println("the si ="+ s);
	}
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
	    System.out.println("enter priciple, rate,and time:");
	    double p=sc.nextDouble();
	    double r=sc.nextDouble();
	    double t=sc.nextDouble();
		sical(p,r,t);
		
	}
}

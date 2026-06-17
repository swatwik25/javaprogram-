import java.util.Scanner;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the temperature in celcius : ");
		double c=sc.nextDouble();
		double f=(9.0/5)*c+32;
		System.out.println(c+"degree celsius is = "+f+" degree in fahanenheit.");
	}
}
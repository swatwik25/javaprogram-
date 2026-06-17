import java.util.Scanner;
class Test
{
	public static void main(String arg[])
	{   
		Scanner sc = new Scanner(System.in); 
		System.out.println("    Enter the length of the rectangle :");
		double l= sc.nextDouble();
		System.out.println("    Enter the breath of the rectangle :");
		double b= sc.nextDouble();
		double a=l*b;
		double p=2*(l+b);
		System.out.println("               The area is : "+a);
		System.out.println("            The perimeter is : "+p);
		
	}
}
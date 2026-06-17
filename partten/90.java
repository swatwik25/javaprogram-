import java.util.Scanner;
class swat
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the salary");
		double sal=sc.nextDouble();
		double da=0,hr =0, total;
		if(sal>=5000)
		{
			da=sal*0.3;
			hr=sal*0.2;
		}
		else 
		{
			da=sal*0.2;
			hr=sal*0.1;
		}
		total = sal+da+hr;
		System.out.println("the basic salary   "+sal);
		System.out.println("the  ds  "+da);
		System.out.println("the hr   "+hr);
		System.out.println("the total salary   "+total);
	}
}
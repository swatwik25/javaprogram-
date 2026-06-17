import java.util.Scanner;
class swat
{
	public static void main(String arg[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("print 5 marks");
		int m1=sc.nextInt();
		int m2=sc.nextInt();
		int m3=sc.nextInt();
		int m4=sc.nextInt();
		int m5=sc.nextInt();
		double avg;
		avg=(m1+m2+m3+m4+m5)/5;

		if (avg>=90)
			System.out.println("grade=o");
		else if (avg>=70)
			System.out.println("grade=A");
		else if (avg>=50)
			System.out.println("grade=B");
		else 
			System.out.println("grade=C");

	}
}
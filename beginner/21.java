///// electric billllllllllllllllllll



import java.util.Scanner;
class swat
{
	public static void main (String arg[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a unit");
		int ut=sc.nextInt();
		double amt;
		if (ut==0)
			amt=30;
		else if(ut<=50)
			amt=30+ut;
		else if(ut<=100)
			amt=30+50+(ut-50)*2;
		else if(ut<=200)
			amt=30+50+100+(ut-200)*3;
		else 
			amt=30+50+100+300+(ut-400)*4;
		if (amt>600)
			amt=amt+amt*0.1;
		System.out.println("total amount ="+amt);

	}
}
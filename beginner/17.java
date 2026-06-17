// '''''''CALCULATOR''''''' two digit



import java.util.Scanner;
class swat

{
	public static void main (String stw[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two number");
		int n1= sc.nextInt();
		int n2=sc.nextInt();
		System.out.println("enter you choice\n1.addition\n2.subtraction\n3.multipication\n4.divide ");
		int choice= sc.nextInt();
		if(choice==1)
			{
				System.out.println("sum ="+(n1+n2));
			}
		else if(choice==2)
			{
				System.out.println("sub ="+(n1-n2));
			}
		else if (choice==3)
			{
				System.out.println("multiply ="+(n1*n2));
			}
		else if(choice==4)
			{
				if (n2==0)
					System.out.println("error !!can not divided by zero :");
				else
				    System.out.println("divide ="+(n1/n2));
			}
		else 
			{
				System.out.println("invalid choice");
			}
	}
}
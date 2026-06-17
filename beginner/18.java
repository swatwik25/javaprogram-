// salary dr hr total;;;;;;;


import java.util.Scanner;
class swat
{
	public static void main (String arg[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a salary");
		int sal= sc.nextInt();
		double dr,hr,total;
		if (sal>=8000)
		{	dr=sal*0.5;
		    hr=sal*0.4;
		}
		else if(sal>=5000)
		{	dr=sal*0.4;
		    hr=sal*0.3;
		}    
		else if(sal>=3000)
		{	dr=sal*0.3;
		    hr=sal*0.2;
		}    
		else
		{ 
			dr=sal*0.2;
		    hr=sal*0.1;
		}    
		total=sal+dr+hr;
		System.out.println("the basic salary = "+ sal);
		System.out.println("the total dr = "+ dr);
		System.out.println("the total hr = "+ hr);
		System.out.println("the total salary = "+ total);


	}  
}
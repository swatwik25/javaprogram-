import java.util.Scanner;
class Test
{
	public static void main(String[]args)
	{
		Scanner sc= new Scanner (System.in);
		double arr[]=new double[50];
		double total=0;
		for(int i=0;i<=50;i++)
		{
			System.out.println("enter the elements of array(negetive to stop)");
			double data=sc.nextDouble();
			if(data<0)
			{
                break;
			}
			else
			{
				arr[i]=data;
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			total+=arr[i];
		}
		System.out.println("the total amount spend is "+total);

		for(int i=0;arr[i]!=0.0;i++)
		{
			System.out.println(arr[i]);
		}
	}
}


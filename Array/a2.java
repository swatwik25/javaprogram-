import java.util.*;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of arry");
		int x=sc.nextInt();
		int arr[]=new int[x];
		int y;
		System.out.println("enter "+x+" element");
		for(y=0;y<x;y++)
		{
			arr[y]=sc.nextInt();
		}
		System.out.println("all "+x+" elements are");
		for(y=0;y<x;y++)
		{
			System.out.println(arr[y]);
		}	
		int s=0;
		for(y=0;y<x;y++)
		{
			s=s+arr[y];
		}
		System.out.println("sum of the element: "+s);
	}
}
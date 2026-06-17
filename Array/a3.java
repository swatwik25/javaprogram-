import java.util.*;
class Test 
{
	public static void main(String[] agrs)
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the number of element in array: ");
		int x= sc.nextInt();
		int arr[]=new int[x];
		int y;
		System.out.println("enter "+x+" elements: ");
		for(y=0;y<x;y++)
		{
           arr[y]=sc.nextInt();
		}
		System.out.println("the elements in the array are : ");
		for(y=0;y<x;y++)
		{
			System.out.println(arr[y]);
		}
	}
}
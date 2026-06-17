//number repet how many time

import java.util.*;
class Test
{
    static void input(int arr[],int size)
    {
       Scanner sc=new Scanner(System.in);
		System.out.println("enter "+size+" elements ");
		for(int index=0;index<size;index++)
		{
			arr[index]=sc.nextInt();
		}
    }
    static void disp(int arr[],int size)
    {
        int index;
        System.out.println("the elements of aaray are: ");
		for(index=0;index<size;index++)
		{
			System.out.println(arr[index]);
		}
    }
    static void sumele(int arr[],int size)
    {
        int index,s=0;
        for(index=0;index<size;index++)
		{
			s=s+arr[index];
		}
		
		System.out.println("the sum of the elementsof array: "+s);
    }
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
        sumele(arr,size);

		
		
		            
		}
}
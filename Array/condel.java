::::::::::::::::::: incomplete :::::::::::::::::::::::


import java.util.*;
 class Test
{
    static void input(int arr[],int size)
    {
       Scanner sc=new Scanner(System.in);
		System.out.println("enter "+size+" elements ");
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.nextInt();
		}
    }
    static void disp(int arr[],int size)
    {
        int i;
         System.out.println("all "+size+" elemnts are ");
		for(i=0;i<size;i++)
		{
			System.out.println(arr[i]);
		}
    }
    static void condel(int arr[],int size)
    {
    	
    }
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
	    condel(arr,size);
		
		}
}








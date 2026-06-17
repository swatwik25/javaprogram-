//serach element occur how many times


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
    static void count(int arr[],int size)
    {
       int sh;
		System.out.println("enter serach element ");
		Scanner sc=new Scanner(System.in);
		sh=sc.nextInt();
		int i,c=0;
		for(i=0;i<size;i++)
		{
		    if(arr[i]==sh)
		    {
		        c++;
		    }
		}
			if(c==0)
		      {
		         System.out.println(sh+" elememnt not found ");
		      }     
			 else
			 {
			  System.out.println(sh+" elememnt  found "+c+" times");
			 }
    }
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
	    count(arr,size);
		
		}
}
//serach element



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
    static void search(int arr[],int size)
    {
      int sh;
		System.out.println("enter serach element ");
		Scanner sc=new Scanner(System.in);
		sh=sc.nextInt();
		int i;
		for(i=0;i<size;i++)
		{
		    if(arr[i]==sh)
		    {
		       break;
		    }
		}
			if(i==size)
		      {
		         System.out.println(sh+" elememnt not found ");
		      }     
			 else
			 {
			  System.out.println(sh+" elememnt  found "+(i+1)+" postion");
			 }
    }
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println(size);
		input(arr,size);
	    disp(arr,size);
	    search(arr,size);
		
		}
}		
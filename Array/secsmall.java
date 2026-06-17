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
         System.out.println("all "+size+" elemnts are ");
		for(index=0;index<size;index++)
		{
			System.out.println(arr[index]);
		}
    }
    static int sumele(int arr[],int size)
    {
        int index,s=0;
        for(index=0;index<size;index++)
		{
			s=s+arr[index];
		}
		return s;
    }
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int index,small=Integer.MAX_VALUE,ssmall=Integer.MAX_VALUE;
		for(index=0;index<size;index++)
		{
			if(small>arr[index])
			{
				ssmall=small;
			   small=arr[index];	
			}
			 if(small>arr[index]&&arr[index]<small)
		   {
			   ssmall=arr[index];
		   }
		}
		
		System.out.println("small element="+small);
		System.out.println("second small element="+ssmall);
		            
		}
}
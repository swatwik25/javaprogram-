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
    
    static void sbig(int arr[],int size)
    {
    	int i,big=Integer.MIN_VALUE,sbig=Integer.MIN_VALUE;

		for(i=0;i<size;i++)
		{
			if(big<arr[i])
			{
				sbig=big;
			   big=arr[i];	
			}
			 if(sbig<arr[i]&&arr[i]!=big)
		   {
			   sbig=arr[i];
		   }
		}
		 System.out.println("big element="+big);
		System.out.println("second big element="+sbig);
    }
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		sbig(arr,size);
		}
}
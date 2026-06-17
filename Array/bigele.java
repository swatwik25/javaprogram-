//bigelement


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
    static int bigele(int arr[],int size)
    {
    	int index,big=arr[0];
    	for(index=1;index<size;index++)
		{
			if(big<arr[index])
			{
			   big=arr[index];	
			}
		}
    	return big;
    }
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int big=bigele(arr,size);
		System.out.println("big element: "+big);       
		}
}
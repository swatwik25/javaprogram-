import java.util.*;
class Test
{
    static void input(int arr[],int size)
    {
       Scanner sc=new Scanner(System.in);
		System.out.println("enter "+size+" elements ");
		for(int index=0;index<size;index++)
		{
			System.out.println("enter "+ (index +1)+ " element:");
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
    static void secbig(int arr[],int size)
    {
    	int index,big=Integer.MIN_VALUE,sbig=Integer.MIN_VALUE;
		for(index=0;index<size;index++)
		{
			if(big<arr[index])
			{
				sbig=big;
			   big=arr[index];
			 
			}
			 if(sbig<arr[index]&&arr[index]<big)
		   {
			   sbig=arr[index];
			   	
		   }
		}

		System.out.println("The second big element in the array : "+sbig);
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
		secbig(arr,size);
		            
		}
}
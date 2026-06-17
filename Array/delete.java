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
    static void delete(int arr[],int size)
    {
    	int s;
    	  Scanner sc=new Scanner(System.in);
    	System.out.println("enter serach element to delete");
    	s=sc.nextInt();
    	int i,c=0;
    	for(i=0;i<size;i++)
    	{
    		if(arr[i]==s)
    		{
    			c=1;
    			break;
    		}
    	}
    	if(c==0)
    	{
    		System.out.println(s+" element not found");
    	}
    	else 
    	{
    		int j;
    		for(j=i;j<size-1;j++)
    		{
    			arr[j]=arr[j+1];
    		}
    		disp(arr,size-1);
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
	    delete(arr,size);
		
		}
}
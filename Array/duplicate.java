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
    static void dup(int arr[],int size)
    {
    	int i,j,k,c=0;
    	for(i=0;i<size-c;i++)
    	{
    		for(j=i+1;j<size-c;j++)
    		{
    			if(arr[i]==arr[j])
    			{
    				for(k=j;k<size-c-1;k++)
    				{
    					arr[k]=arr[k+1];
    				}
    				j--;
    				c++;
    			}
    		}
    	}
    	if(c==0)
    	{
    		System.out.println("no duplicate found");
    		return;
    	}
    	disp(arr,size-c);
       
    }
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
	    dup(arr,size);
		
		}
}
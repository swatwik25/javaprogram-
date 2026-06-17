import java.util.Scanner;
class Test
{
	static void input(int arr[],int size)
	{
		Scanner sc=new Scanner(System.in);
     System.out.println("enter the required aaray");
		 for(int i=0;i<size;i++)
		     {
			     arr[i]=sc.nextInt();
		     }
	}
	static void disp(int arr[],int size)
	{
		System.out.println("the given array is :");
		for(int i=0;i<size;i++)
		{
			System.out.print(arr[i]+"  ");
		}
		System.out.println();
	}
	static void sort(int arr[],int size)
	{
		int temp=0;
		int j;
		for(int i=0;i<arr.length;i++)
		{
           for(j=i+1;j<arr.length;j++)
           {
              if(arr[j]<arr[i])
              {
              	  temp=arr[i];
                  arr[i]=arr[j];
                  arr[j]=temp;
              }
           }
		}
		System.out.println();
		System.out.println("sorted array: ");
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i] + "  ");
		}
		System.out.println();
	}
	public static void main(String arg[])
	{
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the size of thr array: ");
    int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
		disp(arr,size);
		sort(arr,size);
		
		
		
	}
}


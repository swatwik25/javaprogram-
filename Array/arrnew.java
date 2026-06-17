import java.util.*;
class Test
{
	static void  input1(int arr1[],int x)
	{
		 Scanner sc=new Scanner(System.in);
   		System.out.println("enter "+x+" element");
		for(int i=0;i<x;i++)
		{
			arr1[i]=sc.nextInt();
		}
	} 
	static void  input2(int arr2[],int y)
	{
		 Scanner sc=new Scanner(System.in);
		System.out.println("enter "+y+" element");
		for(int i=0;i<y;i++)
		{
			arr2[i]=sc.nextInt();
		}
	} 
	static void  display1(int arr1[],int x)
	{
   		for(int i=0;i<x;i++)
   		{
			System.out.println(arr1[i]);
		}
	} 
	static void  display2(int arr2[],int y)
	{
   		for(int i=0;i<y;i++)
   		{
			System.out.println(arr2[i]);
		}
	} 
	static void merge(int arr1[],int arr2[],int x,int y)
	{
		System.out.println("the element after merging the both of the elements :");
		int merge[]=new int[x+y];
    	int i=0,j=0,k=0;
    	while(i<x|| j<y)
    	{
    		if (i<x)
    		{
    			merge[k++]=arr1[i++];
    		}
    		if(j<y)
    		{
    			merge[k++]=arr2[j++];
    		}
    	}
    	int z=x+y;
    	display1(merge,z);
    }
    static void bigele(int arr1[],int arr2[],int x,int y)
    {
    	int big=arr1[0];
    	for(int i=0;i<x;i++)
    	{
    		if(arr1[i]>=big)
    			big=arr1[i];
    	}
    	for(int i=0;i<x;i++)
    	{
    		if(arr2[i]>=big)
    			big=arr2[i];
    	}
    	System.out.println("the biggest element of the merged array is : "+big);

    }
    static void sum(int arr1[],int arr2[],int x,int y)
    {
    	int sum =0;
    	for(int i=0;i<x;i++)
    	{
    		sum+=arr1[i];

    	}
    	for(int i=0;i<y;i++)
    	{
    		sum+=arr2[i];
    	}
    	System.out.println("The sum of the elements of the array is : "+sum);

    }
    static void smallele(int arr1[],int arr2[],int x,int y)
    {
    	int small=arr1[0];
    	for(int i=0;i<x;i++)
    	{
    		if(arr1[i]<=small)
    			small=arr1[i];
    	}
    	for(int i=0;i<x;i++)
    	{
    		if(arr2[i]<=small)
    			small=arr2[i];
    	}
    	System.out.println("the biggest element of the merged array is : "+small);

    }



	public static void main (String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of the 1st array");
		int x = sc.nextInt();
		int arr1[]=new int[x];
		input1(arr1,x);
		System.out.println("enter the size of the 2nd array");
		int y= sc.nextInt();
		int arr2[]=new int[y];
		input1(arr2,y);
		//System.out.println("the elements of 1st array:");
		//display1(arr1,x);
		//System.out.println("the elements of 2nd array:");
		//display2 (arr2,y);
		System.out.println("ater almerge");
		merge(arr1,arr2,x,y);
		bigele(arr1,arr2,x,y);
 		sum(arr1,arr2,x,y);
 		smallele(arr1,arr2,x,y);



	}

}
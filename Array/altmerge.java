import java.util.*;
 class Test
{
    static void inputA(int arrA[],int sizeA)
    {
       Scanner sc=new Scanner(System.in);
		System.out.println("enter "+sizeA+" elements ");
		for(int i=0;i<sizeA;i++)
		{
			arrA[i]=sc.nextInt();
		}
    }
    static void inputB(int arrB[],int sizeB)
    {
       Scanner sc=new Scanner(System.in);
		System.out.println("enter "+sizeB+" elements ");
		for(int i=0;i<sizeB;i++)
		{
			arrB[i]=sc.nextInt();
		}
    }
     static void dispA(int arrA[],int sizeA)
    {
        int i;
         System.out.println("all "+sizeA+" elemnts are ");
		for(i=0;i<sizeA;i++)
		{
			System.out.println(arrA[i]);
		}
    }
    static void dispB(int arrB[],int sizeB)
    {
        int i;
         System.out.println("all "+sizeB+" elemnts are ");
		for(i=0;i<sizeB;i++)
		{
			System.out.println(arrB[i]);
		}
    }
    static void altmerge(int arrA[],int arrB[],int sizeA,int sizeB)
    {
    	System.out.println("the array after alternate merging");
    	int merge[]=new int[sizeA+sizeB];
    	int i=0,j=0,k=0;
    	while(i<sizeA || j<sizeB)
    	{
    		if (i<sizeA)
    		{
    			merge[k++]=arrA[i++];
    		}
    		if(j<sizeB)
    		{
    			merge[k++]=arrB[j++];
    		}
    	}
    	int x=sizeA+sizeB;
    	dispA(merge,x);
    	
    }
   
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array A");
		int sizeA=sc.nextInt();
		int arrA[]=new int[sizeA];
		inputA(arrA,sizeA);
		System.out.println("enter how many element store in array B");
		int sizeB=sc.nextInt();
		int arrB[]=new int[sizeB];
		inputB(arrB,sizeB);
	    dispA(arrA,sizeA);
	    dispB(arrB,sizeB);
	    altmerge(arrA,arrB,sizeA,sizeB);
	    
		
		}
}


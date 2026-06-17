array
___

int a;
a=10;
a=20;
a=30;
sop(a);


o/p:
here all previous value loss
30



int a,b,c;
a=10;
b=20;
c=30;
sop(a+" "+b+" "+c);

here all data store differnt differnt location
3 data  3 variale
100 data 100 variable

all data same type it is possible use array concept (condtion all data must be same type)


array
___
(1)1d array
(2)mult  array (2d ,3d,...)

1d array creation
_____
datatype arrname[];
arrname=new datatype[size];

or
datatype arrname[]=new datatype[size];



int arr[];
arr=new int[3];
System.out.pritln(arr[0]);
System.out.pritln(arr[1]);
System.out.pritln(arr[2]);
//System.out.pritln(arr[3]);   // error arrayIndexboundofexception

o/p:
0
0
0

int arr[];
arr=new int[3];
arr[0]=10;
arr[1]=20;
arr[2]=30;
System.out.pritln(arr[0]);
System.out.pritln(arr[1]);
System.out.pritln(arr[2]);

o/p:
10
20
30

single line array initlization
___________
datatype arrname[]={list of data };

int arr[]={10,20,30};
System.out.println(arr.length);

o/p:
3

display arrayelement in forward 
____________

int arr[]={10,20,30};
int index;
for(index=0;index<arr.length;index++)
{
	System.out.println(arr[index]);
}

display arrayelement in backward
____________
int arr[]={10,20,30};
int index;
for(index=arr.length-1;index>=0;index--)
{
	System.out.println(arr[index]);
}


sum of element 
_________
int arr[]={10,20,30};
int index;
int s=0;
for(index=0;index<arr.length;index++)
{
	s=s+arr[index];
}
System.out.println("sum of element="+s);



keyboard input dispaly and sum of element
_____________
import java.util.*;

Scanner sc=new Scanner(System.in);
int arr[]=new int[3];
int index;
System.out.println("enter 3 elements ");
for(index=0;index<3;index++)
{
	arr[index]=sc.nextInt();
}

System.out.println("all 3 elemnts are ");
for(index=0;index<3;index++)
{
	System.out.println(arr[index]);
}
int s=0;
for(index=0;index<arr.length;index++)
{
	s=s+arr[index];
}
System.out.println("sum of element="+s);


 

import java.util.*;

Scanner sc=new Scanner(System.in);
System.out.println("enter how many element store in array ");
int size=sc.nextInt();
int arr[]=new int[size];
int index;
System.out.println("enter "+size+" elements ");
for(index=0;index<size;index++)
{
	arr[index]=sc.nextInt();
}

System.out.println("all "+size+" elemnts are ");
for(index=0;index<size;index++)
{
	System.out.println(arr[index]);
}
int s=0;
for(index=0;index<size;index++)
{
	s=s+arr[index];
}
System.out.println("sum of element="+s);


utility class  contain only static method 
________________

import java.util.*;
public class Test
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

		
		int s=sumele(arr,size);
		
		System.out.println("sum of element="+s);
		            
		}
}











import java.util.Scanner;

class ArrayProcessor {
    private int[] arr;
    private int size;

    // Method to take input
    public void inputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many elements to store in array: ");
        size = sc.nextInt();
        arr = new int[size];

        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
    }

    // Method to display array
    public void displayArray() {
        System.out.println("All " + size + " elements are:");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }
    }

    // Method to calculate and return sum
    public int calculateSum() {
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += arr[i];
        }
        return sum;
    }
}

// Main class
public class ArrayMain {
    public static void main(String[] args) {
        ArrayProcessor ap = new ArrayProcessor();
        ap.inputArray();
        ap.displayArray();
        int total = ap.calculateSum();
        System.out.println("Sum of elements = " + total);
    }
}






using constructor
_________

import java.util.Scanner;

class ArrayProcessor {
    private int[] arr;
    private int size;

    // Constructor to initialize size and array
    public ArrayProcessor(int size) {
        this.size = size;
        arr = new int[size];
    }

    // Method to take input
    public void inputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
    }

    // Method to display array
    public void displayArray() {
        System.out.println("All " + size + " elements are:");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }
    }

    // Method to calculate and return sum
    public int calculateSum() {
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += arr[i];
        }
        return sum;
    }
}

// Main class
public class ArrayMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many elements to store in array: ");
        int size = sc.nextInt();

        // Create object with constructor
        ArrayProcessor ap = new ArrayProcessor(size);
        ap.inputArray();
        ap.displayArray();
        int total = ap.calculateSum();
        System.out.println("Sum of elements = " + total);
    }
}



bigelement
______
import java.util.*;
public class Test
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
		System.out.println("big element="+big);       
		}
}














smallelement in array
_______


import java.util.*;
public class Test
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
    static int smallele(int arr[],int size)
    {
    	int index,s=arr[0];
    	for(index=1;index<size;index++)
		{
			if(s>arr[index])
			{
			   s=arr[index];	
			}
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
		int small=smallele(arr,size);
		System.out.println("small element="+small);       
		}
}



second biggest element in array 
__________
import java.util.*;
public class Test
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
		
		System.out.println("big element="+big);
		System.out.println("second big element="+sbig);
		            
		}
}


serach element
_________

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
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int ser;
		System.out.println("enter serach element ");
		ser=sc.nextInt();
		int index;
		for(index=0;index<size;index++)
		{
		    if(arr[index]==ser)
		    {
		       break;
		    }
		}
			if(index==size)
		      {
		         System.out.println(ser+" elememnt not found ");
		      }     
			 else
			 {
			  System.out.println(ser+" elememnt  found "+(index+1)+" postion");
			 }
		}
}




serach element occur how many times
_________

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
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int ser;
		System.out.println("enter serach element ");
		ser=sc.nextInt();
		int index,c=0;
		for(index=0;index<size;index++)
		{
		    if(arr[index]==ser)
		    {
		        c++;
		    }
		}
			if(c==0)
		      {
		         System.out.println(ser+" elememnt not found ");
		      }     
			 else
			 {
			  System.out.println(ser+" elememnt  found "+c+" times");
			 }
		}
}





serach element replace element
_________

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
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int ser,rep;
		System.out.println("enter serach element  and replace ment");
		ser=sc.nextInt();
		rep=sc.nextInt();
		int index,c=0;
		for(index=0;index<size;index++)
		{
		    if(arr[index]==ser)
		    {
		        arr[index]=rep;
		    }
		}
	  System.out.println("after replacement elements are ");
	  disp(arr,size);
		}
}

return index first serach element
____________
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
    static int index(int arr[],int size,int ser)
    {
   	 int i;
		for(i=0;i<size;i++)
		{
		    if(arr[i]==ser)
		    {
		       return i;
		    }
		}
		return -1;
    }
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int ser;
		System.out.println("enter serach element ");
		ser=sc.nextInt();
		int c=index(arr,size,ser);
		if(c==-1)
		{
		  System.out.println("element not found");
		}
		else
		{
		  System.out.println("element avaliable "+c+" index");
		}
}
}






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
    static int firstindex(int arr[],int ser)
    {
   	 int i;
		for(i=0;i<arr.length;i++)
		{
		    if(arr[i]==ser)
		    {
		       return i;
		    }
		}
		return -1;
    }
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int ser;
		System.out.println("enter serach element ");
		ser=sc.nextInt();
		int c=firstindex(arr,ser);
		if(c==-1)
		{
		  System.out.println("element not found");
		}
		else
		{
		  System.out.println("element avaliable "+c+" index");
		}
}
}



last index element
______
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
    static int lastindex(int arr[],int ser)
    {
   	 int i;
		for(i=arr.length-1;i>=0;i--)
		{
		    if(arr[i]==ser)
		    {
		       return i;
		    }
		}
		return -1;
    }
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
		int ser;
		System.out.println("enter serach element ");
		ser=sc.nextInt();
		int c=lastindex(arr,ser);
		if(c==-1)
		{
		  System.out.println("element not found");
		}
		else
		{
		  System.out.println("element avaliable "+c+" index");
		}
}
}
















each element occur how many times
____________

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
  
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
	   int i,j,c=1;
	   for(i=0;i<size;i++)
	   {

	       c=1;
	       if(arr[i]==-1)
	       {
	       	   continue;
	       }
	       for(j=i+1;j<size;j++)
	       {
	       	     if(arr[j]==-1)
	       	     {
	       	     	 continue;
	       	     }
	             if(arr[i]==arr[j])
	             {
                       c++;
                       arr[j]=-1;
	             }
	       }
	       System.out.println(arr[i]+" element found "+c+"  times");
	   }
}
}



which element occur max times
____________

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
  
    
	public static void main(String arg[])
	{
		           Scanner sc=new Scanner(System.in);
		System.out.println("enter how many element store in array ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		input(arr,size);
	    disp(arr,size);
	   int i,j,c=0,c1=0,ele=0;
	   for(i=0;i<size;i++)
	   {

	       c=1;
	       if(arr[i]==-1)
	       {
	       	   continue;
	       }
	       for(j=i+1;j<size;j++)
	       {
	       	     if(arr[j]==-1)
	       	     {
	       	     	 continue;
	       	     }
	             if(arr[i]==arr[j])
	             {
                       c++;
                       arr[j]=-1;
	             }
	       }

	       if(c>c1)
	       {
              ele=arr[i];
              c1=c;
	       }
	   }
      System.out.println(ele+" element found "+c1+" max time occur");

}
}


int arr[]={ 5,7,8,9,12};



5 element initilzation   sum  1st index+ 3rd index

int arr[]={ 5,7,8,9,12};
int s=arr[1]+arr[3];
System.out.println("sum of element"+s);


check 3rdindex   even or odd

int arr[]={ 5,7,8,9,12};
int no=arr[3];
if(no%2==0)
{
	System.out.println("even number ");
}
else
{
	System.out.println("odd number ");
}
sum of odd index element

int arr[]={ 5,7,8,9,12};
int s=0,i;
for(i=0;i<arr.length;i++)
if(i%2!=0)
{
	 s=s+arr[i];
}
System.out.println("sum of element="+s);



add first and last element check no is even or odd

int arr[]={ 5,7,8,9,12};
System.out.println("sum of element="+arr[0]+arr[arr.length-1]);




int arr[]={ 5,8,4,2};
int i,j,temp;
for(i=0;i<arr.length-1;i++)
{
	for(j=i+1;j<arr.length;j++)
	{
	    if(arr[i]>arr[j])
 	    {
	        temp=arr[i];
	        arr[i]=arr[j];
	        arr[j]=temp;
	    }
	}

}
System.out.println("after sorting");
for(i=0;i<arr.length;i++)
{
	System.out.print(arr[i]);
}


after sorting 
_____
(1) smallest element
(2)second smallest
(3)bigest
(4)second bigest
(5)each element occue how many times
(6)max occur times
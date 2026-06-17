import java.util.*;
class Test
{
	static void input(int arr[][],int r,int c)
	{
		Scanner sc=new Scanner(System.in);
         System.out.println("enter "+(r*c)+" element");
		int i,j;
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
	}
	static void disp(int arr[][],int r,int c)
	{
		int i,j;
        System.out.println("elements of are");
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}
	} 
	static void add(int A[][],int B[][],int C[][],int r1,int c1)
	{
		int i,j=0;
		for( i=0;i<r1;i++)
		{
			
			for( j=0;j<c1;j++)
			{
				C[i][j]=A[i][j]+B[i][j];
			}
		}
	}
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		int A[][];
		System.out.println("Enter 1st matrics  no. of r and c");
		int r1=sc.nextInt();
		int c1=sc.nextInt();
		A=new int[r1][c1];
		input(A,r1,c1);
		System.out.println("Enter 2nd matrics  no. of r and c");
		int r2=sc.nextInt();
		int c2=sc.nextInt();
		if(c1!=c2 && r1!=r2)
		{
			System.out.println("Matrics addition not possible :");
		}
		
		int B[][]=new int[r2][c2];
		int C[][]=new int[r1][c1];
		input(B,r2,c2);
		disp(A,r1,c1);
		disp(B,r2,c2);
		add(A,B,C,r1,c1);
		System.out.println("After the addition of matrics :");
		disp(C,r1,c2);	
	}
}
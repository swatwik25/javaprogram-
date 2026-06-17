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
        System.out.println("elements are");
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}
	} 
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		int arr[][];
		System.out.println("enter the no. of r and c");
		int r=sc.nextInt();
		int c=sc.nextInt();
		arr=new int[r][c];
		input(arr,r,c);
		disp(arr,r,c);
		
		
	}
}
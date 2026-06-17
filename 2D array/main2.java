import java.util.*;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		int arr[][];
		System.out.println("enter the no. of r and c");
		int r=sc.nextInt();
		int c=sc.nextInt();
		arr=new int[r][c];
		System.out.println("enter "+(r*c)+" element");
		int i,j;
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("elements are");
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				System.out.println(arr[i][j]+"\t");
			}
			System.out.println();
		}
	}
}
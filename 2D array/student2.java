import java.util.*;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		int mark[][];
		System.out.println("enter the no. of student and sudject");
		int n=sc.nextInt();
		int s=sc.nextInt();
		mark=new int[n][s];
		if (s>=5)
		{
			System.out.println("the no. of subject ");
		}
		else 
		{
			int i,j;
		for(i=0;i<n;i++)
		{
			System.out.println("enter student "+(i+1));
			for(j=0;j<s;j++)
			{
                System.out.print("enter mark: ");
				mark[i][j]=sc.nextInt();
			}
		}
		int t=0;
		System.out.println("stud\tmath\tphy\tchem\tcompu\ttotal\tavg");
		for(i=0;i<n;i++)
		{
			System.out.print((i+1)+"\t");
			for(j=0;j<s;j++)
			{
				System.out.print(mark[i][j]+"\t");
				t=t+mark[i][j];
			}
			System.out.println(t+"\t"+t/n);
			t=0;
		}
		}
	}
}
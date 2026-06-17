import java.util.*;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		int mark[][];
		mark=new int[3][4];
		int i,j;
		for(i=0;i<3;i++)
		{
			System.out.println("enter student "+(i+1));
			for(j=0;j<4;j++)
			{
                System.out.print("enter mark: ");
				mark[i][j]=sc.nextInt();
			}
		}
		int t=0;
		System.out.println("stud\tmath\tphy\tchem\tcompu\ttotal\tavg");
		for(i=0;i<3;i++)
		{
			System.out.print((i+1)+"\t");
			for(j=0;j<4;j++)
			{
				System.out.print(mark[i][j]+"\t");
				t=t+mark[i][j];
			}
			System.out.println(t+"\t"+t/4);
			t=0;
		}
	}
}
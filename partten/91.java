class swat
{
	public static void main(String arg[])
	{
		int i,j;
		for(i=1;i<=5;i++)
		{
			for(j=(5-i);j>=1;j--)
			{
				System.out.print(" ");
			}
			for(j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			for(j=0;j<=4;j++)
			{
				System.out.println("*");
			}
	       System.out.println();
		}
	}
}
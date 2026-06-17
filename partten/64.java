class swat
{
	public static void main(String arg[])
	{
		int i,j;
		for(i=4;i>=1;i--)
		{
			
			for(j=1;j<=(i);j++)
			{
				System.out.print(j);
           }
           if(i==4)
           {
           	for(j=i-1;j>=1;j--)
           	{
           		System.out.print(j);
           	}
           	System.out.println();
           	continue;
           }
           for(j=(4-i);j>=1;j--)
			{
				System.out.print(" ");
			}
			for(j=(3-i);j>=1;j--)
			{
				System.out.print(" ");
			}
			for(j=i;j>=1;j-- )
			{
				System.out.print(j);

           }

			System.out.println();

		}
	}
}
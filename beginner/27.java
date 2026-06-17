 class swat 
{
	public static void main(String arg[])
	{
		int i;
		i=1;
		System.out.println("A");
		while(i<7)
		{
			System.out.println("B");
			i++;
			if (i>=4)
			{
				continue;
			}
            System.out.println("C");
			
		}
		System.out.println("D");
		System.out.println(i);
		
	}
}
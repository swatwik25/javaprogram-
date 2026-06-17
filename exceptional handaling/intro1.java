class Test
{
	public static void main (String arg[])
	{
		int a=arg.length;
		System.out.println(a);
		int i;
		for (i=0;i<a;i++)
		{
			System.out.println("the element in "+i+" position: "+arg[i]);
		}
		 int no1=Integer.parseInt(arg[0]);
	   int no2=Integer.parseInt(arg[1]);
	   System.out.println("the sum of two number is : "+(no1+no2));
	}
}





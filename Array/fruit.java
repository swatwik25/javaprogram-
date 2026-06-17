class Test
{
	public static void main(String arg[])
	{
		String[] fruit={"apple","banana","mango"};
		System.out.println(fruit[0]);
		System.out.println(fruit[2]);
		for(int i=0;i<fruit.length;i++)
		{
			System.out.println(i+" : "+fruit[i]);
		}
		for(String x: fruit)
		{
			System.out.println(x);
		}
	}
}
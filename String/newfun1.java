class Test
{
	public static void main (String arg[])
	{
		String s="apple,banana,grape";
		String[] fruits=s.split(",");
		for(String f : fruits)
		{
			System.out.println(f);
		}
	}
}

class Test
{
	public static void main(String arg[])
	{
		String s="ram is a good boy";
		String words[]=s.split(" ");
		
		for(int i = words.length - 1; i >= 0; i--)
		{
           System.out.print(words[i]+" ");
		}
		
	}
}

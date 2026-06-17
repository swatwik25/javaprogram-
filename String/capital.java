class Test
{
	static void cap(String s)
	{
		String words[]=s.split(" ");
		String result=" ";
		for(String w:words)
		{
			String capitalized= w.substring(0,1).toUpperCase()+w.substring(1);
			result +=capitalized +" ";
		}
		System.out.println(result.trim());
	}
	public static void main (String arg[])
	{
		String s="ram is a good boy and he is good at cricket";
		cap(s);
		
	}
}
class Test
{
	static void first(String s)
	{
		String words[]=s.split(" ");
		for(String w:words)
		{
			System.out.print(w.charAt(0)+"  ");
		}
		System.out.println();
	}
	static void capital(String s)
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
		first(s);
		System.out.println();
		capital(s);
		
	}
}
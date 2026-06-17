class Test
{
	public static void main (String arg[])
	{
		String s="ram is a good boy";
		String words[]=s.split(" ");
		String result=" ";
		char first=s.charAt(0);
		if(first>='a' && first<='z')
		{
			result=result+(char)(first-32);
		}
		else
		{
			result=result + first;o
		}
		for(int i=1;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(s.charAt(i-1)==' ' && ch>= 'a' && ch<='z')
			{
				result=result+ (char)(ch-32);
			}
			else 
			{
				result=result+ ch;
			}
		}
		System.out.println(result.trim());
	}
}
class Test
{
	public static void main(String []args)
	{
		String str="ram is a good boy";
		String revstr=" ";
		char ch;
		for(int i=0;i<str.length();i++)
		{
			ch=str.charAt(i);
			revstr=ch+revstr;
			
		}
		System.out.println("Reversed string is : "+ revstr);
	}
}
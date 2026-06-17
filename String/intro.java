class Test
{
	public static void main(String arg[])
	{
		String s=new String("swatwik");
		String s1=new String("swatwik");
		String s2="swatwik";
		String s3="swatwik";
		System.out.println(s==s1);
		System.out.println(s2==s3);
		System.out.println(s2==s1);
        System.out.println(s.equals(s));
        System.out.println(s.equalsIgnoreCase(s));

	}
}
// METHOD HIDDING

class parent
{
	static void marry()
	{
		System.out.println("gita");
	}
}
class child extends parent
{
	static void marry()
	{
		System.out.println("rita");
	}
}
class test
{
	public static void main(String arg[])
	{
		
		parent p=new parent();
		p.marry();
		p=new child();
		p.marry();
	}
}
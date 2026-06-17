class parent
{
	int marry()
	{
		System.out.println("gita");
		return 0;
	}
}
class child extends parent
{
	int marry()
	{
		System.out.println("rita");
		return 0;
	}
}
class test
{
	public static void main(String arg[])
	{
		child p=new child();
		parent c=new parent();
		p.marry();
		c.marry();
	}
}
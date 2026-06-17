class parent
{
	int marry()
	{
		System.out.println("rita");
		return 0;
	}
}
class child extends parent 
{
	int marry()
	{
		System.out.println("gita");
		return 0;
	}
}
class test
{
	public static void main(String arg[])
	{
		parent p=new child();
		p.marry();
	}
}
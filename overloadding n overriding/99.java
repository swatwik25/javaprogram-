class parent
{
	void property()
	{
		System.out.println("land + money + car");
	}
	void marry()
	{
		System.out.println("ria");
	}
}
class child extends parent
{
	void marry()
	{
		System.out.println("gita");
	}
}
class test
{
	public static void main(String arg[])
	{
		child c=new child();
		c.property();
		c.marry();
	}
}
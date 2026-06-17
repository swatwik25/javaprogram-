class parent 
{
	void marry()
	{
		System.out.println("sita");
	}
}
class child extends parent
{
	public void marry()
	{
		System.out.println("gita");
	}
} 
class test
{
	public static void main(String arg[])
	{
		parent p=new child();
		p. marry();
	}
}
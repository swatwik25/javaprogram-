class parent 
{
	public void marry()
    {
    	System.out.println("rita");
    }
}
class child extends parent
{
	public void marry ()
	{
		System.out.println("gita");
	}
}
class test
{
	public static void main(String arg[])
	{
		parent p=new parent();
		p.marry();
	}
}
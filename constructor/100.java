class a
{
	static int x=1;
	int y=10;
	{
		System.out.println("non static variable:"+y);
	}
    static
    {
    	System.out.println("static variable:"+x);
    }
    a()
    {
    	System.out.println("a constructor");
    }
}
class b extends a
{
	static int p=100;
	int q=1000;
	{
		System.out.println("non static variable:"+q);
	}
	static
	{
		System.out.println("static variable:"+p);
	}
	b()
	{
		System.out.println("b constructor");
	}
}
class test
{
	public static void main(String arg[])
	{
		b ob=new b();
		b obj=new b();
	}
}
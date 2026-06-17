class swat
{
	void f1()
	{
		System.out.println("f1 method non static");
	}
	static void f2()
	{
		System.out.println("f2 method static");
	}
	void show()
	{
		System.out.println("nonstatic show method");
		f2();                                                 //directly
		swat.f2();                                            // by classname
		swat s=new swat();
		s.f2();                                               //not required
        System.out.println("-----------");
        f1();                                                 //DIRECT better
        s.f1();
	}
	public static void main(String arg[])
	{
		swat s1=new swat();
		s1.show();                                             //by objectreference
	}
}
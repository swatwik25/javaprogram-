package pk ;
class A
{
	A()
	{
		System.out.println("A show");
	}
	void show()
	{
		System.out.println("show method");
	}
}
class B
{
	A ob=new A();
	B()
	{
		System.out.println("a show");
	}

}
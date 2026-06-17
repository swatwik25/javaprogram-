class A
{
	void show()
	{
		System.out.println("non static");
	}

}
class test
{
	public static void main(String arg[])
	{
		A ob=new A();
	ob.show();
	}
}


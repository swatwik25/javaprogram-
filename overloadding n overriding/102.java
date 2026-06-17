class arith
{
	public void add(double x,int y)
	{
		System.out.println("sum="+(x+y));
	}
	void add(int x,double y)
	{
		System.out.println("sum="+(x+y));
	}
}
class test
{
	public static void main(String arg[])
	{
		arith ob=new arith();
		ob.add(2.5,6);

	}
}
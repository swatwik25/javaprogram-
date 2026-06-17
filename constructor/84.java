class circle
{
	private int R;
	circle()
	{

	}
	circle(int a)
	{
		R=a;
	}
	void show()
	{
		System.out.println("the radius of the circle ="+ R);
	}
	double area()
	{
	     return(3.14*R*R);
	}
	double perimeter()
	{
		 return(3.14*2*R);
	}

}
class test
{
	public static void main(String arg[])
	{
		circle c=new circle();
		c.show();
		System.out.println("the area of thr circle ="+c.area());
		System.out.println("the perimeter of thr circle ="+c.perimeter());
		circle c1=new circle(7);
		c1.show();
		System.out.println("the area of thr circle ="+c1.area());
		System.out.println("the perimeter of thr circle ="+c1.perimeter());
	}
} 
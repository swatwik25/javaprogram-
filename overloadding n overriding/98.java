class mesurment
{
	void area(int a,int b)
	{
		System.out.println("the area of the rectangle :"+(a*b));
	}
	void area(double a)
	{
		System.out.println("the area of circle :"+(3.14*a*a));
	}
	void area(int a)
	{
		System.out.println("the area of the square :"+(a*a));
	}
}
 class test
{
	public static void main(String arg[])
	{
		mesurment ob=new mesurment();
		ob.area(2,3);
		ob.area(6.7);
		ob.area(9);
	}
}




































































































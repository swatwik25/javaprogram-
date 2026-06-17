class square
{
	private int S; 
	square()
	{

	}
	square(int a)
	{
		S=a;
	}
	void show()
	{
		System.out.println("the side of square ="+S);
	}
	int area()
	{
		return(S*S);
	}
	int perimeter()
	{
		return(4*S);
	}
}
class test
{
	public static void main(String arg[])
	{
		square s=new square();
		s.show();
		System.out.println("the area of square ="+s.area());
		System.out.println("the perimeter of square ="+s.perimeter());
        square s1=new square(7);
        s1.show();
		System.out.println("the area of square ="+s1.area());
		System.out.println("the perimeter of square ="+s1.perimeter());


	}
}
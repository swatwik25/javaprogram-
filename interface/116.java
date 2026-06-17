interface a
{
	int area()
}
interface p extends a  
{
	int perimeter()
}
class square implements p  
{
	int side;
	square(int side)
	{
		this.side=side;
	}
	int area()
	{
		return (side*side);
	}
	int perimeter()
	{
		return (4*side);
	}
}
class rectangle implements p  
{
	int l;
	int b;
	rectangle(int l,int b)
	{
		this.l=l;
		this.b=b;
	}
	int area()
	{
		return (b*l);
	}
	int perimeter()
	{
		return (2*(l+b));
	}
}
class test
{
	public static void main (String arg[])
	{
		p ob=new square(5);
		p obj=new rectangle(6,8);
		System.out.println("the area of square"+ob.area());
	}
}

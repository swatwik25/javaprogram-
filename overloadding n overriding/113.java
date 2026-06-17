abstract class shape
{
	abstract int perimeter();
}
class square extends shape
{
	int side;
	square(int side)
	{
		this.side=side;
	}
	int perimeter()
	{
		
		return (4*side); 
	}
}
class rectangle extends shape
{
	int l;
	int b;
	rectangle(int l,int b)
	{
      this.l=l;
      this.b=b;
	}
	int perimeter()
	{
	   return (2*(l+b));
	}
}
class test
{
	public static void main(String arg[])
	{
		shape ob=new square(6);
		shape obj=new rectangle(6,8);
		System.out.println("the perimeter of square = "+ ob.perimeter());
		System.out.println("the perimeter of rectangle = "+ obj.perimeter());
	}
}
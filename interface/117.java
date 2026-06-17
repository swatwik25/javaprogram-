interface shape


{


	int area();

	int perimeter();

}

class square implements shape

{

	int side;

	square(int side)

	{

		this.side=side;

	}

	 public int area()

	{

		return (side*side);

	}

	public int perimeter()

	{

		return (4*side);

	}

}

class rectangle implements shape

{

	int l;

	int b;

	rectangle(int l,int b)

	{

		this.l=l;

		this.b=b;

	}

	public int area()

	{


		return (b*l);

	}

	public int perimeter()

	{

		return (2*(l+b));

	}

}


class test

{

	public static void main (String arg[])

	{

		shape ob=new square(5);

	    shape obj=new rectangle(6,8);


		System.out.println("the area of square ="+ob.area());

		System.out.println("the perimeter of square ="+ob.perimeter());

		System.out.println("the area of rectangle ="+obj.area());

		System.out.println("the perimeter of rectangle ="+obj.perimeter());

	}

}
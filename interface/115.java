interface shape
{
	int area();
}
 class square implements shape
{
	int a;
	square(int a)
	{
		this.a=a;
	}
	public int area()
	{
		return (a*a);
	}
}
 class rectangle implements shape
{
	int l;
	int b;
	rectangle(int l, int b)
	{
		this.l=l;
		this.b=b;
	}
	public int area()
	{
		return (l*b);
	}
}
class test
{
   public static void main(String[] args) 
   {
	 shape ob=new square(5);
	 shape obj=new rectangle(6,8);
	 System.out.println("the area of square ="+ob.area());
	 System.out.println("the area of rectangle ="+obj.area());	
   }
	
}
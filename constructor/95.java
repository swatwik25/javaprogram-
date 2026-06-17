//  krz-dgsh-dhe



class a
{
	int x;
	a()
	{
		x=10;
	}
	a(int x)
	{
		this.x=x; 
	}
	void disp()
	{
		System.out.println("x value  "+x);
	}
}
class b extends a 
{
	int y;
	b()
	{
		y=20;
	}
	b(int x,int y)
	{
		super(x);
		this.y=y;
	}
	void look()
	{
		System.out.println("y value  "+y);
	} 
}
class test
{
	public static void main(String arg[])
	{
		b ob=new b();
		b obj=new b(30,40);
        ob.disp();
        ob.look();
        obj.disp();
        obj.look();
	}
}












































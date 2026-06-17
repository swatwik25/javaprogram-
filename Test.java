package pk3;
class Engine
{
	void show()
	{
		System.out.println("Engine strat");
	}
}
class car
{
	Engine e=new Engine();
	void look()
	{
		e.show();
		System.out.println("car start");
	}
}
class Test
{
	public static void main(String arg[])
	{
		car c=new car();
	c.look();
	}
}
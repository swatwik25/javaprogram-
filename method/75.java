class test
{
	static void show()
	{
		System.out.println("static show method");
	}
	public static void main (String arg[])
	{
		show(); //direct
		test.show();  //byclassname
		test t= new test();
		t.show(); //by objectreference
		new test().show(); //by object
	}
}
class swat
{
      void show()
	{
		System.out.println("nonstatic show method");
	}
	public static void main (String arg[])
	{
		//show(); //direct
		//test.show();  //byclassname
		swat t= new swat();
		t.show(); //by objectreference
		new swat().show(); //by object
	}
}
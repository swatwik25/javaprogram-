class arith
{
  void add()
  {
  	int a=2,b=3,s;
  	s=a+b;
  	System.out.println("sum ="+s);
  }
  void add(int a,int b)         //2 argument
  {
  	System.out.println("sum="+(a+b));
  }
  void add(int a,int b,int c)    //3 argument
  {
  	System.out.println("sum="+(a+b+c));
  }
  void add(double a, double b)    
  {
  	System.out.println("sum="+(a+b));
  }
   void add(double a, int b)
  {
  	System.out.println("sum="+(a+b));
  }
   void add(int a, double b)
  {
  	System.out.println("sum="+(a+b));
  }
}
class test
{
	public static void main (String arg[])
	{
		arith ob=new arith();
		 ob.add(3,5);
		 ob.add(3,5,6);
		 ob.add(3.4,5.6);
		 ob.add(3.5,6);
		 ob.add(3,9.0);
	}
}
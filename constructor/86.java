import java.util.Scanner;
class time
{
	private int h,m,s;
	time(int a, int b,int c)
	{
		h=a;
		m=b;
		s=c;
	}
	static void add(time t1,time t2,time t3)
	{
      t3.h=t1.h+t2.h;
      t3.m=t1.m+t2.m;
      t3.s=t1.s+t2.s;
	}
	void show()
	{
		System.out.println(h+"."+m+"."+s);
	}
}
class test
{
	public static void main(String arg[])
	{
		time t1=new time(3,45,55);
		time t2=new time(5,01,17);
		time t3=new time(0,0,0);
		time.add(t1,t2,t3);
		t1.show();
		t2.show();
		t3.show();
		
	}
}
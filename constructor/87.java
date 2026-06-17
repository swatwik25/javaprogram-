import java.util.Scanner;
class time
{
	int h,m,s;
	time(int a,int b,int c)
	{
		h=a;
		m=b;
		s=c;
	}
	static void add(time t1, time t2, time t3)
	{
		t3.h=t1.h+t2.h;
		t3.m=t1.m+t2.m;
		t3.s=t1.s+t2.s;
		if (t3.s>=60)
		{
			t3.s=t3.s%60;
			t3.m=t3.m+1;
		}
		if (t3.m>=60)
		{
			t3.m=t3.m%60;
			t3.h=t3.h+1;
		}
		if(t3.h>=12)
		{
			t3.h=t3.h/12;
		}
	}
	void show()
	{
		System.out.println(h+":"+m+":"+s);
    }
}
class test
{
	public static void main(String arg[])
	{
		time t1=new time(6,55,11);
		time t2=new time(6,35,15);
        time t3=new time(0,0,0);
        time.add(t1,t2,t3);
        t1.show();
        t2.show();
        t3.show();
	}
}































































































































































































































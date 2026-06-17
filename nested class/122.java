package pk1;
public class P
{
	private int a=10;
	int b=20;
	protected int c=30;
	public int d=40;
	public static void main(String arg[])
	{
	  P ob=new P();
	  System.out.println(ob.a);
	  System.out.println(ob.b);
	  System.out.println(ob.c);
	  System.out.println(ob.d);
	}
} 


package pk1;
public class Q
{
	
	public static void main(String arg[])
	{
	  P ob=new P();
	 // System.out.println(ob.a); error
	  System.out.println(ob.b);
	  System.out.println(ob.c);
	  System.out.println(ob.d);
	}
} 


package pk1;
public class R extends P
{
	
	public static void main(String arg[])
	{
	  R ob=new R();
	// System.out.println(ob.a); error
	  System.out.println(ob.b);
	  System.out.println(ob.c);
	  System.out.println(ob.d);
	}
} 





package pk2;
import pk1.P;
public class T
{
	
	public static void main(String arg[])
	{
	  P ob=new P();
	 //System.out.println(ob.a);  error
	 // System.out.println(ob.b); error
	 // System.out.println(ob.c); error
	  System.out.println(ob.d);
	}
} 



package pk2;
import pk1.P;
public class S extends P
{
	
	public static void main(String arg[])
	{
	  S ob=new S();
	// System.out.println(ob.a);   error
	// System.out.println(ob.b); error
	 System.out.println(ob.c); 
	  System.out.println(ob.d);
	}
} 



package pk2;
public class U 
{
	
	public static void main(String arg[])
	{
	  S ob=new S();
	// System.out.println(ob.a);   error
	// System.out.println(ob.b); error
	// System.out.println(ob.c);  error
	  System.out.println(ob.d);
	}
}
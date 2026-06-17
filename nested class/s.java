package pk2;
import pk1.p;
public class s extends p
{
	
	public static void main(String arg[])
	{
	  s ob=new s();
	// System.out.println(ob.a);  // private
	 //System.out.println(ob.b); // default
	 System.out.println(ob.c); // protected
	  System.out.println(ob.d);//public
	}
} 
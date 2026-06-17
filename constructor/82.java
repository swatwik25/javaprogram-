class employee
{
	private String name;
	private int sal;
	private int ex;
	private String id;
	private String br;
     employee(String n,int s,int e,String i,String b)    //initlization
     {
          name=n;
          sal=s;
          ex=e;
          id=i;
          br=b;
     }
     void disp()
     {
        System.out.println("my name= "+name);
         System.out.println("my salary= "+sal);
          System.out.println("my experience= "+ex);
          System.out.println("my id= "+id);
         System.out.println("my branch= "+br);
     }
}
class Test
{
	public static void main(String arg[])
	{

	   employee s=new employee();
	  
	  Student s1=new Student();
	   
	    s.disp();
	  s1.disp();
	   
	}
}
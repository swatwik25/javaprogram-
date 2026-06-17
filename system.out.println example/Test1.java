package pk;
class AA
{
	AA()
	{
		System.out.println("AC");
	}	
}
class BB
{
	static AA ob=new AA();
	BB()
	{
		System.out.println("BC");
	}
}
public class Test1 
{

	public static void main(String[] args) 
	{
       BB obj=new BB();
       BB obj1=new BB();
       System.out.println(obj.ob);
       System.out.println(obj1.ob);
	   System.out.println(BB.ob);
		
     
	}
}
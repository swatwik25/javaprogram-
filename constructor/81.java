class emp
{
	String name;
	int sal;
	int ex;
	String id;
	String br;
}
class test
{
	public static void main (String arg[])
	{
		emp e=new emp();
		e.name="subham";
		e.sal=50000;
		e.ex=5;
		e.id="26918";
		e.br="computer science";
		System.out.println("name of employee ="+ " "+e.name);
		System.out.println("salary of employee ="+" "+ e.sal);
		System.out.println("experience of employee ="+" "+ e.ex);
		System.out.println("id of employee ="+ " "+e.id);
		System.out.println("branch of employee ="+" "+ e.br);
		emp e1=new emp();
		e1.name="mahesh";
		e1.sal=100000;
		e1.ex=4;
		e1.id="97318";
		e1.br="mechanical";
		System.out.println("name of employee ="+ " "+e1.name);
		System.out.println("salary of employee ="+" "+ e1.sal);
		System.out.println("experience of employee ="+" "+ e1.ex);
		System.out.println("id of employee ="+ " "+e1.id);
		System.out.println("branch of employee ="+" "+ e1.br);
		
	}	
}
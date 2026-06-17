class student 
{
	private String name;
	private int rollno;
	private double mark;
	student()
	{

	}
	student(String name,int rollno,double mark)
	{
		this.name=name;
		this.rollno=rollno;
		this.mark=mark;
	}
	String show()
	{
		return "my name="+name+"\nmy rollno="+rollno+"\nmy mark="+mark;
	}
}
class test
{
	public static void main(String arg[])
	{
		student s=new student("muna",1,90.50);
		//System.out.println(s);  give reference (address)
		System.out.println(s);
		System.out.println(s.toString());
		// class.tostring also return reference(add)
		int a=10;
		System.out.println(a);
	}
}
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
	
}
class test
{
	public static void main(String arg[])
	{
		student s=new student("muna",1,90.50);
		System.out.println(s);
		
	}
}
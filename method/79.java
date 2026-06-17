class student
{
	private String name;
	private int rollno;
	private double mark;
	void set()
	{
		name="muna";
		rollno=1;
		mark=90.50;
	}
	void disp()
	{
		System.out.println("my name ="+name);
		System.out.println("my rollno ="+rollno);
		System.out.println("my mark ="+mark);

	}
}
class test
{
	public static void main (String arg[])
	{
       student s=new student();
       s.set();
       s.disp();
	}
}
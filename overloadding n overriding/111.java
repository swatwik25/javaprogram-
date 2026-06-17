/////    :) getClass return the present class ;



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
		System.out.println(s.getClass().getName()); 
		System.out.println(Integer.toHexString(13));  //the hexadecimal vale of 13 is d
	}
}
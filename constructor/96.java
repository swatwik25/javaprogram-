class person
{
	String name;
	int age;
	person()
	{
		name=" ";
		age=0;
	}
	person(String name,int age)
	{
		this.name= name;
		this.age= age;
	}
	void display()
	{
		System.out.println("the name of the person  " + name);
		System.out.println("the age of the person  " + age);
	}
	void setName(String n)
	{
		this.name=n;
	}
	 String getName()
	{
		return name;
	}
	void setAge(int a)
	{
		this.age=a;
	}
	 int getAge()
	{
		return age;
	}
}
class student extends person 
{ 
  int rollno;
  double mark;
  student()
  {
  	rollno=0;
  	mark=0.0;
  }
  student(String n,int a,int r, double m)
  {
  	super(n,a);
  	this.rollno=r;
  	this.mark=m;
  }
  void look()
  {
  	System.out.println("the rol no of the student is  "+ rollno);
  	System.out.println("the mark obtain by the student  "+ mark);
  }
  void setRolno(int r)
	{
		this.rollno=r;
	}
	 int getRollno()
	{
		return rollno;
	}
	void setMark(double m)
	{
		this.mark=m;
	}
	double getMark()
	{
		return mark;
	}

}
class test
{
	public static void main (String arg[])
	{
		student ob=new student();
		student obj=new student("swatwik",18,44,85.08);
		obj.display();
		obj.look();
		obj.setAge(19);
		System.out.println("the age of the person  "+ obj.getAge());                 
	}
}
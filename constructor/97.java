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
		System.out.println("the name of the person : " + name);
		System.out.println("the age of the person  :" + age);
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
class employee extends person 
{
  int id;
  String branch;
  double salary;
  employee()
  {
  	id=0;
  	branch=" ";
  	salary=0.0;
  }
  employee(String n,int a,int i,String b,double s)
  {
  	super(n,a);
  	this.id=i;
  	this.branch=b;
  	this.salary=s;
  }
  void look()
  {
  	System.out.println("the id of the employee  :"+id);
  	System.out.println("the branchchossen by the employee : "+branch);
  	System.out.println("the salary of the employee  :"+salary);
  }
  void setId(int i)
  {
    this.id=i;
  }
  int getId()
  {
  	return id;
  }
  void setBranch(String b)
  {
  	this.branch=b;
  }
  String getBranch()
  {
    return branch;
  }
  void setSalary(double s)
  {
  	this.salary=s;
  }
  double getSalary()
  {
  	return salary;
  }
}
class test
{
	public static void main(String arg[])
	{
		employee ob=new employee("ram",18,12345,"data science",60000.35);
		ob.display();
		ob.look();
		ob.setAge(45);
		System.out.println("the updated age  :"+ob.getAge());
	}
}
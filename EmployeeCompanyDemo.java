package pk;
class Person
{
	String name;
	Person(String name)
	{
		this.name=name;
	}
	void showPersonInfo()
	{
		System.out.println("name: "+ name);
	}
}
class Company
{
  String companyName;
  String location;
  Company(String companyName,String location)
{
	this.companyName=companyName;
	this.location=location;
}
void showCompanyInfo()
{
	System.out.println("Company: "+ companyName);
	System.out.println("Location: "+location);
}
}
class Employee extends Person
{
	int empid;
	Company company;
	Employee(String name,int empid,Company company)
	{
		super(name);
		this.empid=empid;
		this.company=company;
	}
	void showEmployeeInfo()
	{
		showPersonInfo();
		System.out.println("EmployeeID: "+ empid);
		company.showCompanyInfo();
	}
}

public class EmployeeCompanyDemo
{
	public static void main(String arg[])
	{
		Company c=new Company("NRL","assam");
		Employee e=new Employee("mr.ram",1845,c);
		e.showEmployeeInfo();
	}
}
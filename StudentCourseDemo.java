package pk;
class Person
{
	String Name;
    Person(String Name)
    {
    	this.Name=Name;
    }
    void showPerson()
    {
    	System.out.println("Name: "+Name);
    }
}
class Course
{
	String courseName;
	int fee;
	Course(String courseName,int fee)
	{
		this.courseName=courseName;
		this.fee=fee;
	}
	void showCourse()
	{
		System.out.println("CourseName; "+ courseName);
		System.out.println("Fee: "+ fee);
	}
}
class Student extends Person
{
	int rollno;
	String schoolName;
	Course course;
	Student (String Name,int rollno,String schoolName,Course course)
	{
		super(Name);
		this.rollno=rollno;
		this.schoolName=schoolName;
		this.course=course;
	}
	void showStudent()
	{
    showPerson();
	System.out.println("Roll no: "+ rollno);
	System.out.println("SchoolName: "+ schoolName);
	course.showCourse();
	}
}
public class StudentCourseDemo
{
	public static void main(String arg[])
	{
		Course c=new Course("Core JAVA",5000);
		Student s=new Student("swatwik",18,"Kendriya Vidhyalaya",c);
		s.showStudent();
	}
}

import java.util.*;
class Student

{
	public static void main (String arg [])
	{
		List<String> student= new ArrayList<>();
		student.add("swatwik");
		student.add("puja");
		student.add("mummy");
		System.out.println(student);
		student.add("papa");
		System.out.println(student);  

        List<String> student1= new ArrayList<>();
		student1.add("ram");
		student1.add("sita");
		student1.add("gita");
		student.addAll(student1);
		System.out.println(student);		
	}
}
import java.util.*;
class Test
{
	static double Area(double a)
     {
     	double area=a*a;
     	return area;
     }
     static double Area(double a,double b)
     {
     	double area=a*b;
     	return area;
     }
     static double Area(double a,boolean b)
     {
     	double area=Math.PI*a*a;
     	return area;
     }
    static double Area(double a,double b,boolean c)
     {
     	double area=0.5*a*b;
     	return area;
     }
     public static void main(String[]args)
     {
     	//System.out.println("The area of square = "+Area(4.0));
     	//System.out.println("The area of rectangle = "+Area(4.8,5.9));
     	//System.out.println("The area of circle = "+Area(4.0,true));
     	//System.out.println("The area of triangle = "+Area(5.7,9.0,false));
     	Scanner sc =new Scanner(System.in);
     	System.out.println("Enter whose area u want : ");
        System.out.println("1.square\n2.rectangle\n3.circle\n4.triangle");
        int choice=sc.nextInt();
        
     }
}

import java.util.Scanner;
class swat
{
	public static void main (String arg[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter choice \n1.square\n2.rectengle\n3.circle");
		int choice=sc.nextInt();
		Switch(choice)
		{
		case 1 :
			System.out.println("enter the side of suqare");
			int s=sc.nextInt();
			int area;
			area=(s*s);
			System.out.println("the area of square is "+area);break;
		case 2:
		    System.out.println("enter the lenght of rectengle");
		    	int l=sc.nextInt();
		    System.out.println("enter the breath of rectengle");
		    int b=sc.nextInt();
		    area=l*b;
		    System.out.println("the area of rectangle is "+area);break;
		case 3:
		    System.out.println("enter the radius of circle");
		    double r=sc.nextDouble();
		    area=3.214*r*r;
		    System.out.println("the area of circle is "+area);break;
        default :
        	System.out.println("invalid choice");



		}

	}
}
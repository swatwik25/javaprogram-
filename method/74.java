import java.util.Scanner;
class swat
{
	public static void main (String arg[])
     {
     	Scanner sc=new Scanner(System.in);
     	System.out.println("enter two number");
     	int num1=sc.nextInt();
     	int num2=sc.nextInt();
     	System.out.println("enter the choice\n1.multilpy\n2.addition\n3.subtraton ");
     	int a=sc.nextInt();
     	switch(a)
     	{
     	case 1:System.out.println("the multiply of two number is"+ " "+(num1*num2));break;
        case 2:System.out.println("the addition of two number is"+ " "+(num1+num2));break;
        case 3:System.out.println("the subtraton of two number is"+ " "+(num1-num2));break;
        default :System.out.println("invalid choice");
     	}
     }
}
abstract class shape
{
	abstract int perimeter();
}
class square extends shape // also a abstrsct class extends by shap
{
	int side;
	square(int side)    //parametric constructor(single argument)
	{
		this.side=side;
	}
	int perimeter()  //overriding
	{
		
		return (4*side); 
	}
}
class rectangle extends shape
{
	int l;               // initialisation
	int b;
	rectangle(int l,int b)  //parametric constructor(double argument)
	{
      this.l=l;
      this.b=b;
	}
	int perimeter()     // overriding
	{
	   return (2*(l+b));
	}
}
class test
{
	public static void main(String arg[])
	{
		shape ob=new square(6);        
		shape obj=new rectangle(6,8);
		System.out.println("the perimeter of square = "+ ob.perimeter());
		System.out.println("the perimeter of rectangle = "+ obj.perimeter());
	}
}
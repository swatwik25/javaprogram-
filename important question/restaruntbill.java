import java.util.Scanner; 
 class Test 
{
	public static void main(String[] args) 
	{
	    Scanner sc=new Scanner(System.in);
	    System.out.println("enter your bill:");
	    int bill=sc.nextInt();
	    int remainder=bill%20;
	    int round=0;
	    if(remainder<10)
		{
	           round=bill-remainder;
	    }
	    else
	    {
	        round=bill+(20-remainder);

	    }
	    int amount=1000-round;
	    System.out.println("your total return is  "+amount);

}
  
    
}
class MyRunnable   implements Runnable 
{
	public void run ()
	{
		int i;
		for(i=1;i<=5;i++)
		{
			System.out.println("child thread "+i);
		}
	}
}
class Test
{
	 public static void main(String[] args) 
	{
		MyRunnable r=new MyRunnable();
		Thread th=new Thread(r);
		th.start();
		int i;
		for(i=1;i<=5;i++)
		{
			System.out.println("main thread "+i);
		}	
	}
}
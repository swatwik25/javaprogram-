class MyThread extends Thread
{
	public void run()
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
	public static void main(String arg[])
	{
	     MyThread t1=new MyThread();
	     t1.start();
	      int i;
	     for(i=1;i<=5;i++)
	     {
	        System.out.println("main thread "+i);
	     }
	}
}

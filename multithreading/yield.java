class MyYieldThread extends Thread 
{
    private String threadName;

    MyYieldThread(String name) 
    {
        this.threadName = name;
    }

    public void run()
     {
        for (int i = 1; i <= 5; i++)
         {
            System.out.println(threadName + " - Count: " + i);
            
            // Yielding control to other threads
            Thread.yield();
        }
        System.out.println(threadName + " has finished.");
    }
}

class Test
 {
    public static void main(String[] args)
     {
        MyYieldThread t1 = new MyYieldThread("Thread-A");
        MyYieldThread t2 = new MyYieldThread("Thread-B");

        t1.start();
        t2.start();
    }
}


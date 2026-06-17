class MyThread implements Runnable 
{
    public void run() 
    {
        System.out.println("Thread is running...");
    }

    public static void main(String[] args)
     {
        MyThread obj = new MyThread();         // Step 1: Create a Runnable object
        Thread t = new Thread(obj);            // Step 2: Wrap it inside a Thread object
        t.start();                             // Step 3: Start the thread
    }
}

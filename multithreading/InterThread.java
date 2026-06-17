class Message
 {
    String message;
    boolean hasMessage = false;

    public synchronized void send(String msg)
     {
        while (hasMessage) 
        {
            try 
            {
                wait(); // wait if message already sent
            } catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
        message = msg;
        hasMessage = true;
        System.out.println("Sent: " + msg);
        notify(); // notify receiver
    }

    public synchronized void receive() 
    {
        while (!hasMessage) 
        {
            try                 
            {
                wait(); // wait until message is sent
            } catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
        System.out.println("Received: " + message);
        hasMessage = false;
        notify(); // notify sender
    }
}

class MessageSender extends Thread 
{
    Message message;

    MessageSender(Message message) 
    {
        this.message = message;
    }

    public void run() 
    {
        message.send("Hello from sender:");
    }
}

class MessageReceiver extends Thread 
{
    Message message;

    MessageReceiver(Message message) 
    {
        this.message = message;
    }

    public void run() 
    {
        message.receive();
    }
}

public class InterThread 
{
    public static void main(String[] args) 
    {
        Message message = new Message();

        MessageReceiver receiver = new MessageReceiver(message);
        MessageSender sender = new MessageSender(message);

        receiver.start(); // Receiver waits first
        sender.start();   // Then sender sends
    }
}

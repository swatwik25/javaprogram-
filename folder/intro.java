import java.io.*;

class Test
 {
    public static void main(String[] args) 
    {
        try 
        {
            FileReader f = new FileReader("gita.txt"); // Correct class name
            int i = f.read();
            while (i != -1) 
            {
                System.out.print((char) i); // use print, not println
                i = f.read();
            }
            f.close();
        }
         catch (IOException e)
          {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

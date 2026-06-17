// Custom checked exception
 class InvalidAgeException extends Exception
 {
    public InvalidAgeException(String mgs)
     {
        super(mgs);
    }
}
public class Testcustomise
 {
     public static void checkAge(int age) throws InvalidAgeException 
    {
        if (age < 18)
         {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
        else
        {
            System.out.println("Valid age: " + age);
        }
    }


    public static void main(String arg[])throws Exception
     {
        try
         {
            checkAge(15);
        } catch (InvalidAgeException e)
         {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }

   
}

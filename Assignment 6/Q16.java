import java.util.Scanner;

class Test 
{

  
    public static boolean isValidPassword(String password) 
    {

        
        if (password.length() < 8) 
        {
            return false;
        }

        int digitCount = 0;

        // Check each character
        for (int i = 0; i < password.length(); i++) 
        {
            char ch = password.charAt(i);

            // Rule 2: Only letters and digits
            if (!Character.isLetterOrDigit(ch)) 
            {

                return false;
            }

            // Rule 3: Count digits
            if (Character.isDigit(ch)) 
            {
                digitCount++;
            }
        }

        // Rule 3: At least two digits
        if (digitCount < 2) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        if (isValidPassword(password)) 
        {
            System.out.println("Valid Password");
        } 
        else 
        {
            System.out.println("Invalid Password");
        }
    }
}

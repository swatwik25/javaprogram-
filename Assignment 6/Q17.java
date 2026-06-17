import java.util.Scanner;

class Test
{
    // Method to display middle character
    public static void printMiddleCharacter(String str)
    {
        int len = str.length();
        int mid;

        if (len % 2 == 0)
        {
            // Even length → print second middle character
            mid = len / 2;
        }
        else
        {
            // Odd length → print the only middle character
            mid = len / 2;
        }

        System.out.println("The middle character in the string: " + str.charAt(mid));
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input a string: ");
        String s = sc.nextLine();

        printMiddleCharacter(s);
    }
}

import java.util.Scanner;

class Test

{

    public static int reverse(int number) 
    {
        int rev = 0;
        number = Math.abs(number);

        while (number > 0) 
        {
            int digit = number % 10;
            rev = rev * 10 + digit;
            number = number / 10;
        }

        return rev;
    }

    

    public static boolean isPalindrome(int number) 
    {
        return number == reverse(number);
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        if (isPalindrome(num)) 
        {
            System.out.println(num + " is a palindrome.");
        } 
        else 
        {
            System.out.println(num + " is not a palindrome.");
        }

       
    }
}

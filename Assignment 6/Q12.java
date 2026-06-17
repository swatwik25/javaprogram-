import java.util.Scanner;

class Test 
{

   static int countVowels(String str) 
    {
        int count = 0;

        for (int i = 0; i < str.length(); i++) 
        {
            char ch = Character.toLowerCase(str.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') 
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int vowels = countVowels(str);

        System.out.println("The number of vowels in \"" + str + "\" is " + vowels);

    }
}

import java.util.Scanner;

class Test 
{

    // Method to convert string to Title Case
    public static String toTitleCase(String str) 
    {
        str = str.toLowerCase();           // Convert entire string to lowercase
        String[] words = str.split(" ");   // Split string into words
        String result = "";

        for (int i = 0; i < words.length; i++) 
        {
            if (words[i].length() > 0) {  // Check word is not empty
                result += Character.toUpperCase(words[i].charAt(0))  // Capitalize first letter
                          + words[i].substring(1)                    // Add rest of the word
                          + " ";                                     // Add space
            }
        }
        return result.trim();  // Remove extra space at the end
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");

        String input = sc.nextLine();

        String titleCase = toTitleCase(input);

        System.out.println("Title Case String: " + titleCase);

        sc.close();
    }
}

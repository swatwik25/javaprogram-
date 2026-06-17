import java.util.Scanner;
class Test
{
    public static int countWords(String str) 
    {
        str = str.trim();
        if (str.isEmpty()) 
        {
            return 0;
        }
        String[] words = str.split(" ");

        return words.length;  
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        int wordCount = countWords(sentence);

        System.out.println( "The total number of words in the sentence is " + wordCount);
    }
}

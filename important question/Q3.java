import java.util.*;
class Test
{
static int countword(String str)
{
 str=str.trim();
 char a=' ';
 int count=1;
 for(int i=0;i<str.length();i++)
 {
    if (str.charAt(i)== a)
    {
    	count+=1;
    }
 }
 return count;
}
 public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        int wordCount = countword(sentence);

        System.out.println( "The total number of word in the sentence is " + wordCount);
    }
}

class Test
{
    public static void main(String arg[]) 
    {
        String s = "Ram is a good boy and he is a good batsman";

        // Step 1: Split the sentence into words
        String[] words = s.split(" ");

        // Step 2: Sort the words manually using bubble sort
        for (int i = 0; i < words.length - 1; i++) 
        {
            for (int j = 0; j < words.length - i - 1; j++)
             {
                // Use compareToIgnoreCase to make it case-insensitive
                if (words[j].compareToIgnoreCase(words[j + 1]) > 0)
                 {
                    // Swap
                    String temp = words[j];
                    words[j] = words[j + 1];
                    words[j + 1] = temp;
                }
            }
        }

        // Step 3: Print the sorted words
        System.out.println("Sorted words:");
        for (String word : words) {
            System.out.print(word + " ");
        }
    }
}

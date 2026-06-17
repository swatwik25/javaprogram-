import java.util.Scanner;

class Test 
{

    
    public static void readInput(int[] counts) 
    {
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Enter numbers between 1 and 100 (enter 0 to stop):");

        while (true) 
        {
            num = sc.nextInt();

            if (num == 0) {
                break; // stop input when 0 is entered
            }

            if (num >= 1 && num <= 100) {
                counts[num]++; // increase count for that number
            }
        }
    }

    // Method to display occurrences of each number
    public static void displayCounts(int[] counts) 
    {
        System.out.println("\nNumber occurrences:");
  
        for (int i = 1; i <= 100; i++) {
            if (counts[i] > 0) {
                System.out.println(i + " occurs " + counts[i] + " time(s)");
            }
        }
    }

    public static void main(String[] args) {

        // Array to store counts of numbers 1 to 100
        int[] counts = new int[101]; // index 0 unused

        // Read input and count occurrences
        readInput(counts);

        // Display the results
        displayCounts(counts);
    }
}

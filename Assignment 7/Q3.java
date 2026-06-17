import java.util.Scanner;

class Test {

    // Method to read and store 10 integers into the array
    public static void readArray(int[] arr) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 10 integers:");
        for (int i = 0; i < arr.length; i++) 
         {
            arr[i] = sc.nextInt();
        }
    }

    // Method to count how many times the searched number appears
    public static int countOccurrences(int[] arr, int key) 
    {
        int count = 0;


        for (int i = 0; i < arr.length; i++) 
        {
            if (arr[i] == key) 
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        // Read array elements
        readArray(arr);
        // Input number to search
        System.out.print("Enter number to search: ");
        int key = sc.nextInt();
        // Count occurrences
        int result = countOccurrences(arr, key);
        // Display result
        System.out.println(key + " appears " + result + " time(s) in the array.");

        
    }
}

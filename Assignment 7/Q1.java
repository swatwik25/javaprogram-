import java.util.*;

class Test
{

    
    public static int findSum(int[] arr) 
    {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) 
        {
            sum += arr[i];
        }

        return sum;
    }

    // Method to calculate average of array elements
    public static double findAverage(int[] arr)
    {
        int sum = findSum(arr);   // reuse sum method
        return (double) sum / arr.length;
    }

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // Input size of array
        System.out.print("Enter size of array (N): ");
        int N = sc.nextInt();

        int[] arr = new int[N];

        // Store random values in array
        System.out.println("Array elements:");
        for (int i = 0; i < N; i++) 
        {
            arr[i] = rand.nextInt(100); // random numbers from 0 to 99
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        // Calculate sum and average
        int sum = findSum(arr);
        double average = findAverage(arr);

        // Display results
        System.out.println("Sum of array elements = " + sum);
        System.out.println("Average of array elements = " + average);

    }
}

import java.util.Random;
class Test {
    // 1. Method to generate and store random values in the array
    public static void fillArray(int[] arr) 
    {
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(29) + 2; // random numbers between 2 and 30
        }
    }
    // 2. Method to print the array elements
    public static void printArray(int[] arr) 
    {
        for (int i = 0; i < arr.length; i++) 
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    // 3. Method to check whether a number is prime
    public static boolean isPrime(int num) 
    {
        if (num <= 1) 
        {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) 
        {
            if (num % i == 0) 
            {
                return false;
            }
        }
        return true;
    }
    // 4. Method to count the number of prime numbers in the array
    public static int countPrimes(int[] arr)
    {
        int count = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            if (isPrime(arr[i])) 
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) 
    {
        int[] arr = new int[10];
        // Fill array with random values
        fillArray(arr);
        // Print array elements
        System.out.println("Array elements:");
        printArray(arr);
        int primeCount = countPrimes(arr);
        System.out.println("Number of prime elements in the array = " + primeCount);
    }
}

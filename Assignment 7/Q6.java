import java.util.Scanner;

class Test {

    // 1. Method to read and store values in the array
    public static void readArray(int[] arr) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter " + arr.length + " elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    // 2. Method to find maximum value
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 3. Method to find minimum value
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    // 4. Method to count occurrences of a given value
    public static int countOccurrences(int[] arr, int value) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                count++;
            }
        }
        return count;
    }

    // 5. Method to find first position of maximum value
    public static int firstPositionOfMax(int[] arr, int max) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == max) {
                return i; // index position
            }
        }
        return -1;
    }

    // 6. Method to find last position of minimum value
    public static int lastPositionOfMin(int[] arr, int min) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == min) {
                return i; // index position
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Read array elements
        readArray(arr);

        // Find max and min
        int max = findMax(arr);
        int min = findMin(arr);

        // Count occurrences
        int maxCount = countOccurrences(arr, max);
        int minCount = countOccurrences(arr, min);

        // Find positions
        int firstMaxPos = firstPositionOfMax(arr, max);
        int lastMinPos = lastPositionOfMin(arr, min);

        // Display results
        System.out.println("\nMaximum value = " + max);
        System.out.println("Maximum occurs " + maxCount + " time(s)");
        System.out.println("First position of maximum value = " + firstMaxPos);

        System.out.println("\nMinimum value = " + min);
        System.out.println("Minimum occurs " + minCount + " time(s)");
        System.out.println("Last position of minimum value = " + lastMinPos);

        sc.close();
    }
}

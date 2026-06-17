import java.util.Scanner;
class Test {
    // 1. Method to read and store 10 integers
    public static void readArray(int[] arr) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }
    // 2. Method to rotate the array clockwise by one position (in-place)
    public static void rotateClockwise(int[] arr) {
        int last = arr[arr.length - 1];  // store last element
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];         // shift elements to the right
        }
        arr[0] = last;                   // place last element at first position
    }
    // 3. Method to print the array
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = new int[10];
        // Read array elements
        readArray(arr);
        // Rotate array clockwise
        rotateClockwise(arr);
        // Display rotated array
        System.out.println("Array after clockwise rotation:");
        printArray(arr);
    }
}

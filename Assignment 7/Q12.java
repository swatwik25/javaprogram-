import java.util.Scanner;

class Test {

    // Method to sort the array using Bubble Sort
    public static void bubbleSort(double[] arr) {
        int n = arr.length;

        for (int pass = 1; pass < n; pass++) {
            for (int i = 0; i < n - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    // Swap adjacent elements
                    double temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr = new double[10];

        // Read 10 double numbers from user
        System.out.println("Enter 10 double numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextDouble();
        }

        // Sort the array using bubble sort
        bubbleSort(arr);

        // Display sorted array
        System.out.println("Sorted numbers (ascending order):");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}

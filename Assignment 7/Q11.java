import java.util.Scanner;

class Test {

    // Method to find the maximum element in the array
    public static double max(double[] array) {
        double maximum = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > maximum) {
                maximum = array[i];
            }
        }

        return maximum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr = new double[10];

        // Read 10 numbers
        System.out.print("Enter ten numbers: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextDouble();
        }

        // Call max method
        double result = max(arr);

        // Display result
        System.out.println("The maximum number is: " + result);

        sc.close();
    }
}

import java.util.Scanner;

class Test {

    // Method to convert decimal number to octal
    public static String decimalToOctal(int decimal) {
        if (decimal == 0) {
            return "0";
        }

        String octal = "";

        while (decimal > 0) {
            int remainder = decimal % 8;
            octal = remainder + octal;   // prepend remainder
            decimal = decimal / 8;
        }

        return octal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read decimal number
        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();

        // Convert to octal
        String octal = decimalToOctal(decimal);

        // Display result
        System.out.println("Octal equivalent: " + octal);

        sc.close();
    }
}

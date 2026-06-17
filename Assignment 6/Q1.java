import java.util.Scanner;

class Test 
 {

    
    public static int additionSimple(int x, int y) 
    {
        return x + y;
    }

    
    public static int subtractionSimple(int x, int y) 
    {
        return y - x;
    }

 

    public static int multiplicationSimple(int x, int y) 
    {
        return x * y;
    }

    
    public static double divisionSimple(int x, int y) 
    {
        if (x == 0) 
        {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return (double) y / x;
    }

    
    public static int remainderSimple(int n, int m) 
    {
        return n % m;
    }

    
    public static double squareRootSimple(int n) 
    {
        if (n < 0) 

        {
            System.out.println("Error: Square root of a negative number is not allowed.");
            return 0;
        }
        return Math.sqrt(n);
    }

   

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        int choice ;
        do 
        {
            System.out.println("\n----- SIMPLE CALCULATOR -----");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Remainder");
            System.out.println("6. Square Root");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            int x, y, n, m;

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter first number (x): ");
                    x = sc.nextInt();
                    System.out.print("Enter second number (y): ");
                    y = sc.nextInt();
                    System.out.println("Result (x + y) = " + additionSimple(x, y));
                    break;

                case 2:
                    System.out.print("Enter first number (x): ");
                    x = sc.nextInt();
                    System.out.print("Enter second number (y): ");
                    y = sc.nextInt();
                    System.out.println("Result (y - x) = " + subtractionSimple(x, y));
                    break;

                case 3:
                    System.out.print("Enter first number (x): ");
                    x = sc.nextInt();
                    System.out.print("Enter second number (y): ");
                    y = sc.nextInt();
                    System.out.println("Result (x * y) = " + multiplicationSimple(x, y));
                    break;

                case 4:
                    System.out.print("Enter first number (x): ");
                    x = sc.nextInt();
                    System.out.print("Enter second number (y): ");
                    y = sc.nextInt();
                    System.out.println("Result (y / x) = " + divisionSimple(x, y));
                    break;

                case 5:
                    System.out.print("Enter number (n): ");
                    n = sc.nextInt();
                    System.out.print("Enter number (m): ");
                    m = sc.nextInt();
                    System.out.println("Result (n % m) = " + remainderSimple(n, m));
                    break;

                case 6:
                    System.out.print("Enter number (n): ");
                    n = sc.nextInt();
                    System.out.println("Result √n = " + squareRootSimple(n));
                    break;

                case 7:
                    System.out.println("Exiting Calculator. Thank you!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

        }
         while (choice != 7);
    }
}

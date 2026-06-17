import java.util.Scanner;

class Test 
{

    
    public static double area(double side) 
    {
        return side * side;
    }

    
    public static double area(double length, double breadth) 
    {
        return length * breadth;
    }

   
    public static double area(double radius, boolean isCircle) 
    {
        return Math.PI * radius * radius;
    }

    
    public static double area(double base, double height, boolean isTriangle) 
    {
        return 0.5 * base * height;
    }


    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int choice;

        do 
        {
            System.out.println("\n=== AREA CALCULATOR (Method Overloading) ===");
            System.out.println("1. Area of Square");
            System.out.println("2. Area of Rectangle");
            System.out.println("3. Area of Circle");
            System.out.println("4. Area of Triangle");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter side: ");
                    double side = sc.nextDouble();
                    System.out.println("Area of Square: " + area(side));
                    break;

                case 2:
                    System.out.print("Enter length: ");
                    double length = sc.nextDouble();
                    System.out.print("Enter breadth: ");
                    double breadth = sc.nextDouble();
                    System.out.println("Area of Rectangle: " + area(length, breadth));
                    break;

                case 3:
                    System.out.print("Enter radius: ");
                    double radius = sc.nextDouble();
                    System.out.println("Area of Circle: " + area(radius, true));
                    break;

                case 4:
                    System.out.print("Enter base: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double height = sc.nextDouble();
                    System.out.println("Area of Triangle: " + area(base, height, true));
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } 
        while (choice != 5);

    }
}

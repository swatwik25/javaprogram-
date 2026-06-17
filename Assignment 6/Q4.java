import java.util.Scanner;

class Test
{

   
    static double area(int n, double side) 
    {
        return (n * side * side) / (4 * Math.tan(Math.PI / n));
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of sides: ");
        int n = sc.nextInt();

        System.out.print("Enter length of each side: ");
        double side = sc.nextDouble();

        double result = area(n, side);

        System.out.println("Area of the regular polygon: " + result);

    }
}

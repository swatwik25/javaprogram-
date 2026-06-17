import java.util.Scanner;
class Test 
{
    public static double min(double[] array) 
    {
        double minimum = array[0];

        for (int i = 1; i < array.length; i++) 
        {
            if (array[i] < minimum) 
            {
                minimum = array[i];
            }
        }
        return minimum;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[10];
        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < arr.length; i++) 
        {
            arr[i] = sc.nextDouble();
        }
        double result = min(arr);
        System.out.println("Minimum value = " + result);
    }
}
 
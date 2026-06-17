import java.util.Scanner;
class Test 
 {
    public static void main(String[] args)
     {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the city name ton found :");
        String search = sc.nextLine();
        String[] cities = {"Delhi", "Mumbai", "Chennai"};
        boolean found = false;
        
        for (String city : cities)
         {
            if (city.equals(search)) 

            {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println(search + " found!");
        else
            System.out.println(search + " not found!");
    }
}

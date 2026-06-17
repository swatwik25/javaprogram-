import java.util.Scanner;

class mobile 
{
    String brand;
    int price;
    static String model = "a2020";

    public void show()
     {
        System.out.println(brand + " : " + price + " : " + model);
    }
}
 class Testi
 {
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        mobile mb1 = new mobile();

        System.out.println("The name of the brand:");
        mb1.brand = sc.nextLine();

        System.out.println("The price of phone:");
        mb1.price = sc.nextInt();

        mb1.show();
    }
}

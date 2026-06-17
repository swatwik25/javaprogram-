import java.util.Scanner;
class Test 
{
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter the number of units consumed: ");
 int u = sc.nextInt();
 double bill = 0;
 if (u <= 50) 
 {
 bill = u * 3.0;
 }
  else if (u <= 200) 
  {
 bill = 50 * 3.0 + (u - 50) * 4.8;  //145 = 145-50= 95
 } 
 else if (u <= 400) // till 400  if unit is btw  200 to 400 
  {
 bill = 50 * 3.0 + 150 * 4.8 + (u - 200) * 5.8;// 300 - 200 = 100 
 }

  else 
  {
 bill = 50 * 3.0 + 150 * 4.8 + 200 * 5.8 + (u - 400) * 6.2;
 }
 System.out.println("Total Electricity Bill: Rs. "+bill);// 34.997=34.99
 System.out.println("Do you want to pay your bill online? (0 if yes ): ");
 int ch = sc. nextInt();
 if (ch == 0) 
 {
 double disc = bill * 0.03;
 System.out.println("You received a online payment discount of Rs. "+ disc);
 System.out.println("Amount Payable: Rs. "+ (bill - disc));
 } 
 else 
 {
 System.out.println("Amount Payable: Rs. "+ bill);
 }
 sc.close();
 }
}
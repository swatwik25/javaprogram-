import java.util.Scanner;
class Test
 {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter a year: ");
 int y = sc.nextInt();
 boolean isLeap = false;
 if (y % 400 == 0) {
 isLeap = true;
 } else if (y % 100 == 0) {
 isLeap = false;
 } else if (y % 4 == 0) {
 isLeap = true;
 } else {
 isLeap = false;
 }
 if (isLeap)
 System.out.println(y + " is a Leap Year.");
 else
 System.out.println(y + " is NOT a Leap Year.");
 sc.close();
 }
}
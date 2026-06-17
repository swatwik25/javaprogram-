1. Divisible by 9
import java.util.*;
public class Test
{
 public static void main(String[] args) 
 {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter a number: ");
 int n = sc.nextInt();
 int sum = 0, temp = n;
 while(temp > 0)
 {
digit=temp % 10;
 sum += digit ;
 temp /= 10 ;
 }
 if(sum % 9 == 0)
 System.out.println(n + " is divisible by 9.");
 else
 System.out.println(n + " is not divisible by 9.");
 }
}














2. Pattern printing
import java.util.*;
class Test
 {
 public static void main(String[] args) 
 {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter number of rows: ");
 int n = sc.nextInt();
 for(int i = 1; i <= n; i++)
 {
 for(int j = 1; j <= i; j++)
 {
 System.out.print(j + "" + (j==i? "" : i));
 }
 System.out.println();
 }
 }
}










3. Even or Odd
import java.util.*;
class Test
 {
 public static void main(String[] args) 
		 {
		 Scanner sc = new Scanner(System.in);
		 int num;
		 do
			 {
			 System.out.print("Enter a number (0 to stop): ");
			 num = sc.nextInt();
			 if(num != 0)
			 System.out.println(num + (num % 2 == 0 ? " is an even number." : " is an odd number."));
			 }
		     while(num != 0);
		 System.out.println("Program terminated.");
		 }
}







4. Guess Number
import java.util.*;
class Test
 {
 public static void main(String[] args) 
 {
 Scanner sc = new Scanner(System.in);
 int random = (int)(Math.random()*10)+1;
 int guess;
 System.out.println("Guess the number between 1 and 10!");
 do{
 System.out.print("Enter your guess: ");
 guess = sc.nextInt();
 if(guess > random) System.out.println("Too high, try again.");
 else if(guess < random) System.out.println("Too low, try again.");
 }while(guess != random);
 System.out.println("Good guess!");
 }

















5. Count and Sum
import java.util.*;
public class CountSum 
{
 public static void main(String[] args) 
 {
	 Scanner sc = new Scanner(System.in);
	 System.out.println("enter three integer : ")
	 int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), sum = 0;
			 for(int i = a; i <= b; i += c)
					 {
							 System.out.print(i + " ");
							 sum += i;
					 }
	 System.out.println("\nThe sum of numbers displayed is " + sum);

  }
}
















6. Palindrome
import java.util.*;
public class Palindrome
 {
 public static void main(String[] args) 
 {
 Scanner sc = new Scanner(System.in);
 System.out.println("eneter a number: ");
 int n = sc.nextInt(), temp = n, rev = 0;
 while(temp != 0)
 {
 rev = rev*10 + temp%10;
 temp /= 10;
 }
 System.out.println("Reversed number: " + rev);
 if(rev == n) System.out.println(n + " is a palindrome.");
 else System.out.println(n + " is not a palindrome.");
 }
}























7. Multiplication Tables
import java.util.*;
class Test 
{
 public static void main(String[] args) 
 {
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
		 System.out.println("Using for (1-3):");
		 for(int i = 1; i<=3; i++) 
		 	{
		 	System.out.println(n+" x "+i+" = "+n*i);
		    }
		 System.out.println("Using while (4-6):");
		 int j = 4;
		 while(j<=6) 
		 	{
		 	 System.out.println(n+" x "+j+" = "+n*j); 
		     j++; 
		    }
		 System.out.println("Using do-while (7-10):");
		 int k = 7;
		 do
		 {
		 System.out.println(n+" x "+k+" = "+n*k);
		 k++;
		 }while(k<=10);
 }
}


















8. GCD
import java.util.*;
class Test
{
  static int gcd(int x, int y)
 {
 while(y != 0)
 {
 int t = x % y;
 x = y;
 y = t;
 }
 return x;
 }
 public static void main(String[] args) 
 {
 Scanner sc = new Scanner(System.in);
 System.out.println("enter two number");
 int a = sc.nextInt(), b = sc.nextInt();
 System.out.println("GCD = " + gcd(a,b));
 }
}

















9. Niven
import java.util.*;
public class Niven {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 int n = sc.nextInt(), temp=n, sum=0;
 while(temp!=0)
 	{ sum += temp%10; temp/=10; }
 if(n % sum == 0) System.out.println(n+" is a Niven number.");
 else System.out.println(n+" is not a Niven number.");
 }
}




























10. Remove Zeros
import java.util.*;
class Test 
 {
 public static void main(String[] args) 

 {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("enter a number :");
		 String s = sc.next();
		 String result = s.replace("0", "");
		 System.out.println("After removing zeros: " + result);
 }
}


















11. Perfect Number
import java.util.*;
public class Perfect {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 int n = sc.nextInt(), sum = 0;
 for(int i=1;i<n;i++)
 if(n%i==0) sum+=i;
 if(sum==n) System.out.println(n+" is a perfect number.");
 else System.out.println(n+" is not a perfect number.");
 }
}












12. Power
import java.util.*;
public class Power {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 int base=sc.nextInt(), exp=sc.nextInt(), res=1;
 for(int i=1;i<=exp;i++) 
 	res= res*base;
 System.out.println(base+" to the power "+exp+" is: "+res);
 }
}












13. Sum Multiples
import java.util.*;
public class Multiples {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 int n=sc.nextInt(), sum=0;
 for(int i=1;i<n;i++)
 if(i%3==0 || i%5==0) sum+=i;
 System.out.println("Sum = " + sum);
 }
}







14. Even Sum Odd Product
import java.util.*;
public class EvenOddSumProd {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 int n=sc.nextInt(), sum=0, prod=1;
 for(int i=1;i<=n;i++){
 if(i%2==0) sum+=i;
 else prod*=i;
 }
 System.out.println("Sum of even = " + sum);
 System.out.println("Product of odd = " + prod);
 }
}















15. Difference
public class Difference {
 public static void main(String[] args) {
 int sumSq = 0, sum = 0;
 for(int i=1;i<=100;i++){
 sumSq += i*i;
 sum += i;
 }
 int diff = (sum*sum) - sumSq;
 System.out.println("Sum of squares = " + sumSq);
 System.out.println("Square of sum = " + (sum*sum));
 System.out.println("Difference = " + diff);
 }
}
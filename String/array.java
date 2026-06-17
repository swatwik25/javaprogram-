import java.util.Scanner;
class Test
{
	public static void main(String arg[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the number of element in thr array:");
		int n=sc.nextInt();
		sc.nextLine();


		String[] arr = new String[n];
		 for(int i=0;i<n;i++)
		 {
		 	arr[i] = sc.nextLine();
		 }

		 System.out.println();
		 System.out.println("the element of the string :");
		 for(String x : arr)
		 {
		 	System.out.println(x);
		 }
	}
}
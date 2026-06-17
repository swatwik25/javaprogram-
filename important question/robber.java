import java.util.Scanner;
 class Test 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of N: ");
        int N = sc.nextInt();

        int[] money = new int[N];
        System.out.print("Enter the amount of money available in each coach: ");
        for (int i = 0; i < N; i++) 
        {
            money[i] = sc.nextInt();
        }

        if (N == 0) 
        {
            System.out.println("Robber can get maximum: 0");
            return;
        }

        if (N == 1) 
        {
            System.out.println("Robber can get maximum: " + money[0]);
            return;
        }

        int[] dp = new int[N];
        dp[0] = money[0];
        dp[1] = Math.max(money[0], money[1]);

        for (int i = 2; i < N; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + money[i]);
        }

        System.out.println("Robber can get maximum: " + dp[N - 1]);
        sc.close();
    }
}

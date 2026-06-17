class Test 
 {
    public static int countDigits(int n) 
    {
        int count = 0;
        while (n != 0) 
        {
            count++;
            n /= 10;
        }
        return count;
    }

    
    public static int power(int a, int b) 
    {
        int result = 1;
        for (int i = 1; i <= b; i++) 
        {
            result *= a;
        }
        return result;
    }

    public static boolean isArmstrong(int n) 
    {
        int original = n;
        int digits = countDigits(n);
        int sum = 0;

        while (n != 0) 
        {
            int digit = n % 10;
            sum += power(digit, digits);
            n /= 10;
        }

        return sum == original;
    }

    
    public static void main(String[] args) 
    {
        int count = 0;

        System.out.println("Armstrong Numbers from 100 to 10000:");

        for (int i = 100; i <= 10000; i++) 
        {
            if (isArmstrong(i)) 
            {
                System.out.println(i);
                count++;
            }
        }

        System.out.println("\nTotal Armstrong Numbers Found: " + count);
    }
}

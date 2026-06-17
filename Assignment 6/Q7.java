class Test 
{

   
    public static int daysinyear(int year) 
    {
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) 
        {
            return 366;
        }
         else
        {
            return 365; 
        }
    }

    public static void main(String[] args) 
    {

        System.out.println("Year\tDays");

        for (int year = 2000; year <= 2026; year++) 
        {
            System.out.println(year + "\t" +daysinyear(year));
        }
    }
}

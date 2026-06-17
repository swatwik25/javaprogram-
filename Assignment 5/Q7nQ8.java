class Test 
 {
    public static void main(String[] args) 
    {

        int n = 5;
        System.out.println("Pattern (a):");
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= i; j++) 
            {
                System.out.print("* ");
            }
            System.out.println();
        }





        System.out.println("\nPattern (b):");
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= i; j++)
            {
                System.out.print(j + " ");
            }
            System.out.println();
        }



        System.out.println("\nPattern (c):");
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= i; j++) 
            {
                System.out.print(i + " ");
            }
            System.out.println();
        }



        System.out.println("\nPattern (d):");
        for (int i = 1; i <= n; i++) 
        {
            char ch = 'A';
            for (int j = 1; j <= i; j++) 
            {
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }




       
        System.out.println("\nPattern ($ - a):");
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= i; j++) 
            {
                System.out.print("$ ");
            }
            System.out.println();
        }




    
        System.out.println("\nPattern ($ - b):");
        for (int i = 1; i <= n; i++) {
            for (int space = n - i; space > 0; space--) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("$ ");
            }
            System.out.println();
        }



        
        System.out.println("Pattern (c):");
        for (int i = n; i >= 1; i--) 
        {
            for (int j = 1; j <= i; j++) 
            {
                System.out.print("$ ");
            }
            System.out.println();
        }

     
        System.out.println("\nPattern (d):");
        for (int i = n; i >= 1; i--)
         {
            for (int space = n; space > i; space--)
             {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) 
            {
                System.out.print("$ ");
            }
            System.out.println();
        }
    }
}

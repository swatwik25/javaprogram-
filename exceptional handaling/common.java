class Test
 {
    public static void main(String[] args)
     {
        // 1. ArithmeticException
        try
         {
            int a = 10 / 0; // Division by zero
        } 
        catch (ArithmeticException e) 
        {
            System.out.println("ArithmeticException: " + e.getMessage());
        }

        // 2. NullPointerException
        try 
        {
            String str = null;
            System.out.println(str.length()); // Accessing null object
        } 
        catch (NullPointerException e) 
        {
            System.out.println("NullPointerException: " + e.getMessage());
        }

        // 3. NumberFormatException
        try 
        {
            int num = Integer.parseInt("abc"); // Invalid number
        }
        catch (NumberFormatException e) 
        {
            System.out.println("NumberFormatException: " + e.getMessage());
        }

        // 4. ArrayIndexOutOfBoundsException
        try 
        {
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]); // Index out of range
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        // 5. StringIndexOutOfBoundsException
        try 
        {
            String s = "Java";
            System.out.println(s.charAt(10)); // Invalid index
        } 
        catch (StringIndexOutOfBoundsException e) 
        {
            System.out.println("StringIndexOutOfBoundsException: " + e.getMessage());
        }

        // 6. ClassCastException
        try 
        {
            Object obj = "Hello";
            Integer i = (Integer) obj; // Wrong casting
        } 
        catch (ClassCastException e) 
        {
            System.out.println("ClassCastException: " + e.getMessage());
        }

        // 7. IllegalArgumentException
        try 
        {
            Thread t = new Thread();
            t.setPriority(20); // Priority should be 1 to 10
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        // 8. NegativeArraySizeException
        try 
        {
            int arr[] = new int[-5]; // Negative size
        } 
        catch (NegativeArraySizeException e) 
        {
            System.out.println("NegativeArraySizeException: " + e.getMessage());
        }

        // 9. UnsupportedOperationException
        try 
        {
            java.util.List<String> list = java.util.Arrays.asList("A", "B", "C");
            list.add("D"); // Fixed size list
        } 
        catch (UnsupportedOperationException e) 
        {
            System.out.println("UnsupportedOperationException: " + e.getMessage());
        }

        // 10. IllegalStateException
        try 
        {
            java.util.Iterator<String> it = java.util.Arrays.asList("X").iterator();
            it.remove(); // Illegal operation
        } 
        catch (IllegalStateException e) 
        {
            System.out.println("IllegalStateException: " + e.getMessage());
        }
    }
}

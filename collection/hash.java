import java.util.*;

 class Hash
 {
    public static void main(String[] args) 
    {
        HashSet<String> set = new HashSet<>();

        // Adding elements
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");  // duplicate, will not be added

        // Display
        System.out.println("HashSet: " + set);

        // Search
        System.out.println("Contains Python? " + set.contains("Python"));

        // Remove
        
        System.out.println("After removing C++: " + set.remove("C++"));

        // Iterate
        for (String s : set)
         {
            System.out.println(s);
        }
    }
}

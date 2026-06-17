import java.util.*;

 class Hash
 {
    public static void main(String[] args)
     {
        HashSet<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("C++");

        System.out.println("Original Set: " + set);

        
        if (set.contains("Python"))
         {
            set.remove("Python");
            set.add("JavaScript");
        }

        System.out.println("Modified Set: " + set);
    }
}

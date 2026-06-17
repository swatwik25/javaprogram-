import java.util.*;

class Test
 {
    public static void main(String[] args) 
    {
        Vector<String> languages = new Vector<>();

        // Add elements
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("Java");

        // Display vector
        System.out.println("Languages: " + languages);

        // Access element
        System.out.println("Element at index 1: " + languages.get(1));

        // Modify element
        languages.set(2, "JavaScript");

        // Search element
        if (languages.contains("Java")) 
        {
            System.out.println("Java exists at index: " + languages.indexOf("Java"));

        // Remove element
        languages.remove("Java"); // removes first "Java"
        System.out.println("After removal: " + languages);

        // Iterate
        System.out.println("Iterating:");
        }
        for (String lang : languages)
         {
            System.out.println(lang);
        }
    }
}

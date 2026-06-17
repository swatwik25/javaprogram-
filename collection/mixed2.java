import java.util.*;

class  Test
 {
    public static void main(String[] args) 
    {
        // 1. Create ArrayList
        ArrayList<String> list = new ArrayList<>();

        // 2. Add Elements
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("JavaScript");
        System.out.println("After Adding: " + list);

        // 3. Search Element
        String search = "Python";
        if (list.contains(search)) 
        {
            System.out.println(search + " found at index " + list.indexOf(search));
        }
         else 
         {
            System.out.println(search + " not found");
        }

        // 4. Remove Element
        list.remove("C++");  // remove by value
        list.remove(0);      // remove by index (removes "Java")
        System.out.println("After Removing: " + list);

        // 5. Display Elements (using loop)
        System.out.println("Displaying one by one:");
        for (String lang : list) 
        {
            System.out.println(lang);
        }

       
    }
}

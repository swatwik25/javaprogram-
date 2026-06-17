import java.util.*;

 class Tree
 {
    public static void main(String[] args) 
    {
        TreeSet<String> set = new TreeSet<>();

        set.add("Banana");
        set.add("Apple");
        set.add("Mango");
        set.add("Apple"); // duplicate ignored

        System.out.println("TreeSet (Sorted): " + set);
    }
}

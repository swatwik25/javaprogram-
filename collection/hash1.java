import java.util.*;

 class Hash
{
    public static void main(String[] args) 
    {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20); 
         set.add(400);
         set.add(0);  
         set.add(2); 
         set.add(202); 

        System.out.println("LinkedHashSet: " + set);
    }
}

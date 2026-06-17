import java.util.*;

class Test
{
    public static void main(String arg[]) 
    {
        
        List<String> list = new ArrayList<>();
        list.add("java");
        list.add("Python");
        list.add("C++");

        
        ListIterator<String> itr = list.listIterator();

        
        System.out.println("Forward Traversal:");
        while (itr.hasNext())
         {
            System.out.println(itr.next());
        }

        
        System.out.println("\nBackward Traversal:");
        while (itr.hasPrevious()) 
        {
            System.out.println(itr.previous());
        }
    }
}

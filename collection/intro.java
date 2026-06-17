import java.util.*;

class Test

{
    public static void main(String[] args) 
    {
        // List Example (ordered, allows duplicates)
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("Java"); // duplicate allowed
        System.out.println("List: " + list);

        // Set Example (unordered, no duplicates)
        Set<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("Java"); // duplicate ignored
        System.out.println("Set: " + set);

        // Queue Example (FIFO)
        Queue<String> queue = new LinkedList<>();
        queue.add("Task1");
        queue.add("Task2");
        queue.add("Task3");
        System.out.println("Queue: " + queue);

        // Map Example (key-value pairs)
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(1, "C++"); // key 1 replaced
        System.out.println("Map: " + map);
    }
}
    
import java.util.*;

 class Test
{
    public static void main(String[] args) 
    {
        // ArrayList Example
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        System.out.println("ArrayList: " + arrayList);

        // LinkedList Example
        List<String> linkedList = new LinkedList<>();
        linkedList.add("C++");
        linkedList.add("Go");
        System.out.println("LinkedList: " + linkedList);

        // Vector Example
        List<String> vector = new Vector<>();
        vector.add("PHP");
        vector.add("Ruby");
        System.out.println("Vector: " + vector);

        // Stack Example
        Stack<String> stack = new Stack<>();
        stack.push("Book1");
        stack.push("Book2");
        System.out.println("Stack Pop: " + stack);
        System.out.println("Stack Pop: " + stack.pop());
    }
}

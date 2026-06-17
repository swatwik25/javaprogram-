import java.util.Stack;

class Test
{
    public static void main(String[] args)
     {
        Stack<String> stack = new Stack<>();

        // Push elements
        stack.push("Java");
        stack.push("Python");
        stack.push("C++");

        // Display Stack
        System.out.println("Stack: " + stack); // [Java, Python, C++]

        // Peek top element
        System.out.println("Top: " + stack.peek()); 

        // Pop element
        System.out.println("Popped: " + stack.pop()); 

        // After Pop
        System.out.println("Stack after pop: " + stack); 

        // Search
        System.out.println("Position of Java: " + stack.search("Java")); // 2

        // Is Empty?
        System.out.println("Is Empty? " + stack.isEmpty()); // false
    }
}

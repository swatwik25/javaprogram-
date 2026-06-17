 class Test
 {
    public static void main(String[] arg) 
    {
        StringBuffer sb = new StringBuffer();

        System.out.println(sb.capacity()); // Output: 16 (default)
        
        sb.append("Hello World");
        System.out.println(sb.capacity()); // Still 16 (not exceeded)
        
        sb.append(" Java awesome");

        System.out.println(sb.capacity()); // Increased (34 = (16*2)+2)
    }
}


class Test
 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        System.out.println(sb.capacity()); // 16
        sb.ensureCapacity(50);
        System.out.println(sb.capacity()); // >= 50
    }
}


public class SB7 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        System.out.println(sb.capacity()); // 16
        sb.append("Hello World Java is powerful!");
        System.out.println(sb.capacity()); // increases dynamically
    }
}



public class SB14 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb.substring(0, 5)); // Hello
    }
}


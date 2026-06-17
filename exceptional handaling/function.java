class Test
{
    public static void main(String[] args) 
    {
        StringBuffer sb = new StringBuffer("Hello moto swatwik");

            sb.append(" World");                  
            System.out.println("Append: " + sb);

            sb.insert(5, " Java");                
            System.out.println("Insert: " + sb);

            sb.replace(0, 5, "Hi");              
            System.out.println("Replace: " + sb);

            sb.delete(3, 8);                      
            System.out.println("Delete: " + sb);

            sb.reverse();                        
            System.out.println("Reverse: " + sb);

            System.out.println("Length: " + sb.length());

            sb.delete(0, 21);
            System.out.println("Delete: " + sb);
            System.out.println("Length: " + sb.length());
            System.out.println("Capacity: " + sb.capacity()); 
    }
}

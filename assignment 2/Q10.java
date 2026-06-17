import java.util.Scanner;

class Test{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int N = sc.nextInt();

        String pattern = ""; // start empty

        for (int i = 1; i <= N; i++) {
            
            if (pattern.isEmpty()) {
                // first row
                pattern = pattern + i;
            } else {
                // next rows follow formula
                pattern = pattern + i + pattern;
            }

            System.out.println(pattern);
        }

        sc.close();
    }
}

import java.util.*;
class Test
{
    


static void disp(int arr[][], int r, int c) {
    System.out.println("Matrix elements:");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            System.out.print(arr[i][j] + "\t");
        }
        System.out.println();
    }
}

static void add(int A[][], int B[][], int C[][], int r, int c) {
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            C[i][j] = A[i][j] + B[i][j];
        }
    }
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter number of rows and columns for Matrix A:");
    int r1 = sc.nextInt();
    int c1 = sc.nextInt();

    System.out.println("Enter number of rows and columns for Matrix B:");
    int r2 = sc.nextInt();
    int c2 = sc.nextInt();

    if (r1 != r2 || c1 != c2) {
        System.out.println("Matrix addition not possible. Row and column sizes must be equal.");
        return;
    }

    int[][] A = new int[r1][c1];
    int[][] B = new int[r2][c2];
    int[][] C = new int[r1][c1];

    System.out.println("Enter elements for Matrix A:");
    input(A, r1, c1);

    System.out.println("Enter elements for Matrix B:");
    input(B, r2, c2);

    System.out.println("Matrix A:");
    disp(A, r1, c1);

    System.out.println("Matrix B:");
    disp(B, r2, c2);

    add(A, B, C, r1, c1);

    System.out.println("Result of Matrix Addition:");
    disp(C, r1, c1);
}

}
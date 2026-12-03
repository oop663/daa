import java.util.Scanner;

public class matrix {

    static void multiply(int[][] A, int[][] B) {

        int m = A.length;
        int n = A[0].length;
        int p = B[0].length;

        int[][] C = new int[m][p];

        long startTime = System.nanoTime();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                for (int k = 0; k < n; k++) {

                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        long endTime = System.nanoTime();

        System.out.println("Resultant Matrix:");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Dimensions of Matrix A
        System.out.print("Enter rows of A: ");
        int m = sc.nextInt();

        System.out.print("Enter columns of A: ");
        int n = sc.nextInt();

        // Dimensions of Matrix B
        System.out.print("Enter rows of B: ");
        int r = sc.nextInt();

        System.out.print("Enter columns of B: ");
        int p = sc.nextInt();

        int[][] A = new int[m][n];
        int[][] B = new int[r][p];

        // Input Matrix A
        System.out.println("Enter elements of Matrix A:");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // Input Matrix B
        System.out.println("Enter elements of Matrix B:");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < p; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        multiply(A, B);

        sc.close();
    }
}
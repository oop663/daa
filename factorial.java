import java.util.Scanner;

public class factorial {

    static long factorialIterative(int n) {

        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    static long factorialRecursive(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorialRecursive(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        long startTime = System.nanoTime();

        long iterative = factorialIterative(n);

        long endTime = System.nanoTime();

        System.out.println("Iterative Factorial: " + iterative);
        System.out.println("Execution Time: " + (endTime - startTime) + " ns");

        startTime = System.nanoTime();

        long recursive = factorialRecursive(n);

        endTime = System.nanoTime();

        System.out.println("Recursive Factorial: " + recursive);
        System.out.println("Execution Time: " + (endTime - startTime) + " ns");

        sc.close();
    }
}
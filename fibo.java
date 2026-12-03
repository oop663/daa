public class fibo {

    // Recursive Approach
    static long fibonacciRecursive(int n) {

        if (n <= 1) {
            return n;
        }

        return fibonacciRecursive(n - 1)
             + fibonacciRecursive(n - 2);
    }

    // Dynamic Programming Approach
    static long fibonacciDP(int n) {

        if (n <= 1) {
            return n;
        }

        long[] dp = new long[n + 1];

        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {

            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int[] sizes = {10, 20, 30, 40};

        for (int n : sizes) {

            System.out.println("Input: " + n);

            // Recursive Approach
            long startTime = System.nanoTime();

            long recursive = fibonacciRecursive(n);

            long endTime = System.nanoTime();

            System.out.println("Recursive Result: " + recursive);

            System.out.println("Recursive Execution Time: "
                    + (endTime - startTime) + " ns");

            // Dynamic Programming Approach
            startTime = System.nanoTime();

            long dp = fibonacciDP(n);

            endTime = System.nanoTime();

            System.out.println("DP Result: " + dp);

            System.out.println("DP Execution Time: "
                    + (endTime - startTime) + " ns");

            System.out.println();
        }
    }
}
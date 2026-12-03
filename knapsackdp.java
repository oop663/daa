public class knapsackdp {

    static void knapsack(int[] wt, int[] val, int W) {

        int n = wt.length;

        int[][] dp = new int[n + 1][W + 1];

        long startTime = System.nanoTime();

        // Fill DP Table
        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= W; w++) {

                if (wt[i - 1] <= w) {

                    dp[i][w] = Math.max(
                        val[i - 1] + dp[i - 1][w - wt[i - 1]],
                        dp[i - 1][w]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        long endTime = System.nanoTime();

        // Display DP Table
        System.out.println("DP Table:");

        for (int i = 0; i <= n; i++) {

            for (int w = 0; w <= W; w++) {

                System.out.print(dp[i][w] + "\t");
            }

            System.out.println();
        }

        // Maximum Profit
        System.out.println("Maximum Profit: " + dp[n][W]);

        // Find selected items
        int w = W;

        System.out.println("Selected Items:");

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                System.out.println("Item " + i
                        + " Weight: " + wt[i - 1]
                        + " Profit: " + val[i - 1]);

                w = w - wt[i - 1];
            }
        }

        System.out.println("Total Weight: " + (W - w));

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }

    public static void main(String[] args) {

        int[] wt = {2, 1, 5, 3};
        int[] val = {300, 200, 400, 500};

        int W = 5;

        knapsack(wt, val, W);
    }
}
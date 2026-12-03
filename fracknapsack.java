import java.util.Arrays;

public class fracknapsack {

    static void knapsack(int[] wt, int[] val, int W) {

        int n = wt.length;

        double[] ratio = new double[n];
        Integer[] items = new Integer[n];

        long startTime = System.nanoTime();

        // Calculate profit-to-weight ratio
        for (int i = 0; i < n; i++) {

            ratio[i] = (double) val[i] / wt[i];
            items[i] = i;
        }

        // Sort items in descending order of ratio
        Arrays.sort(items,
            (a, b) -> Double.compare(ratio[b], ratio[a]));

        double maxProfit = 0;
        int remaining = W;

        double[] selected = new double[n];

        // Select items using Greedy Strategy
        for (int i : items) {

            if (remaining == 0) {
                break;
            }

            if (wt[i] <= remaining) {

                maxProfit += val[i];
                remaining -= wt[i];

                selected[i] = 1.0;

            } else {

                double fraction = (double) remaining / wt[i];

                maxProfit += fraction * val[i];

                selected[i] = fraction;

                remaining = 0;
            }
        }

        long endTime = System.nanoTime();

        // Display selected items
        System.out.println("Selected Items:");

        for (int i : items) {

            if (selected[i] > 0) {

                System.out.println("Item " + (i + 1)
                        + " Fraction: " + selected[i]
                        + " Profit: " + selected[i] * val[i]);
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);

        System.out.println("Total Weight: " + (W - remaining));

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
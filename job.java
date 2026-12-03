import java.util.Arrays;

public class job {

    static void jobSequencing(String[] jobs, int[] deadline,
                              int[] profit) {

        int n = jobs.length;

        Integer[] items = new Integer[n];

        for (int i = 0; i < n; i++) {
            items[i] = i;
        }

        long startTime = System.nanoTime();

        // Sort jobs in descending order of profit
        Arrays.sort(items,
            (a, b) -> Integer.compare(profit[b], profit[a]));

        // Find maximum deadline
        int maxDeadline = 0;

        for (int i = 0; i < n; i++) {
            maxDeadline = Math.max(maxDeadline, deadline[i]);
        }

        // Create time slots
        String[] slot = new String[maxDeadline];

        int totalProfit = 0;
        int jobCount = 0;

        // Schedule jobs
        for (int i : items) {

            for (int j = deadline[i] - 1; j >= 0; j--) {

                if (slot[j] == null) {

                    slot[j] = jobs[i];

                    totalProfit += profit[i];

                    jobCount++;

                    break;
                }
            }
        }

        long endTime = System.nanoTime();

        // Display scheduled jobs
        System.out.println("Selected Job Sequence:");

        for (int i = 0; i < maxDeadline; i++) {

            if (slot[i] != null) {
                System.out.println("Slot " + (i + 1)
                        + ": " + slot[i]);
            }
        }

        System.out.println("Total Jobs: " + jobCount);

        System.out.println("Maximum Profit: " + totalProfit);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }

    public static void main(String[] args) {

        String[] jobs = {"J1", "J2", "J3", "J4", "J5"};

        int[] deadline = {2, 1, 2, 1, 3};

        int[] profit = {100, 19, 27, 25, 15};

        jobSequencing(jobs, deadline, profit);
    }
}
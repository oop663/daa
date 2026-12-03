import java.util.Random;

public class merge {

    static long comparisons = 0;

    static void merge(int[] arr, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        // Merge both sorted subarrays
        while (i <= mid && j <= high) {

            comparisons++;

            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements of left subarray
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // Copy remaining elements of right subarray
        while (j <= high) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // Copy temporary array into original array
        for (int x = 0; x < temp.length; x++) {
            arr[low + x] = temp[x];
        }
    }

    static void mergeSort(int[] arr, int low, int high) {

        if (low < high) {

            int mid = low + (high - low) / 2;

            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);

            merge(arr, low, mid, high);
        }
    }

    public static void main(String[] args) {

        int[] sizes = {1000, 2000, 4000, 8000, 16000};

        Random random = new Random(42);

        for (int n : sizes) {

            int[] arr = new int[n];

            // Generate random array
            for (int i = 0; i < n; i++) {
                arr[i] = random.nextInt(100000);
            }

            comparisons = 0;

            long startTime = System.nanoTime();

            mergeSort(arr, 0, n - 1);

            long endTime = System.nanoTime();

            double nLogN = n * (Math.log(n) / Math.log(2));

            System.out.println("Input Size: " + n);
            System.out.println("Comparisons: " + comparisons);

            System.out.println("Execution Time: "
                    + (endTime - startTime) + " ns");

            System.out.printf("n log n: %.2f%n", nLogN);

            System.out.printf("Comparisons / n log n: %.4f%n",
                    comparisons / nLogN);

            System.out.println();
        }
    }
}
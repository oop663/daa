import java.util.Arrays;
import java.util.Random;

public class quick2 {

    static int comparisons = 0;
    static Random random = new Random();

    static int selectPivot(int low, int high, int strategy) {

        if (strategy == 1) {
            return low;
        }

        else if (strategy == 2) {
            return high;
        }

        else if (strategy == 3) {
            return low + (high - low) / 2;
        }

        else {
            return low + random.nextInt(high - low + 1);
        }
    }

    static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static int partition(int[] arr, int low, int high,
                         int strategy) {

        int pivotIndex = selectPivot(low, high, strategy);

        swap(arr, pivotIndex, high);

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            comparisons++;

            if (arr[j] <= pivot) {

                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }

    static void quickSort(int[] arr, int low, int high,
                          int strategy) {

        if (low < high) {

            int p = partition(arr, low, high, strategy);

            quickSort(arr, low, p - 1, strategy);
            quickSort(arr, p + 1, high, strategy);
        }
    }

    static void testSort(int[] original, int strategy) {

        int[] arr = original.clone();

        comparisons = 0;

        long startTime = System.nanoTime();

        quickSort(arr, 0, arr.length - 1, strategy);

        long endTime = System.nanoTime();

        System.out.println("Sorted Array: "
                + Arrays.toString(arr));

        System.out.println("Comparisons: " + comparisons);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");

        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        System.out.println("Original Array: "
                + Arrays.toString(arr));

        System.out.println("\nFirst Element Pivot:");
        testSort(arr, 1);

        System.out.println("Last Element Pivot:");
        testSort(arr, 2);

        System.out.println("Middle Element Pivot:");
        testSort(arr, 3);

        System.out.println("Random Element Pivot:");
        testSort(arr, 4);
    }
}
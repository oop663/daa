import java.util.Arrays;

public class quick {

    static int comparisons = 0;

    static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            comparisons++;

            if (arr[j] <= pivot) {

                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    static void quickSort(int[] arr, int low, int high) {

        if (low < high) {

            int p = partition(arr, low, high);

            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    static void testSort(int[] arr) {

        comparisons = 0;

        System.out.println("Original Array: "
                + Arrays.toString(arr));

        long startTime = System.nanoTime();

        quickSort(arr, 0, arr.length - 1);

        long endTime = System.nanoTime();

        System.out.println("Sorted Array: "
                + Arrays.toString(arr));

        System.out.println("Comparisons: " + comparisons);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");

        System.out.println();
    }

    public static void main(String[] args) {

        int[] best = {1, 3, 2, 7, 5, 6, 4};
        int[] average = {4, 2, 7, 1, 6, 3, 5};
        int[] worst = {1, 2, 3, 4, 5, 6, 7};
        int[] reverse = {7, 6, 5, 4, 3, 2, 1};

        System.out.println("Best Case:");
        testSort(best);

        System.out.println("Average Case Sample:");
        testSort(average);

        System.out.println("Worst Case (Ascending):");
        testSort(worst);

        System.out.println("Worst Case (Descending):");
        testSort(reverse);
    }
}
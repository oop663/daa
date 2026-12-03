public class select {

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

    static int quickSelect(int[] arr, int low, int high, int k) {

        if (low == high) {
            return arr[low];
        }

        int p = partition(arr, low, high);

        if (p == k) {
            return arr[p];
        }

        else if (p > k) {
            return quickSelect(arr, low, p - 1, k);
        }

        else {
            return quickSelect(arr, p + 1, high, k);
        }
    }

    public static void main(String[] args) {

        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        long startTime = System.nanoTime();

        int result = quickSelect(arr, 0, arr.length - 1, k - 1);

        long endTime = System.nanoTime();

        System.out.println("Kth Smallest Element: " + result);

        System.out.println("Comparisons: " + comparisons);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }
}
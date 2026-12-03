public class maxmin {

    static int comparisons = 0;

    static int[] findMaxMin(int[] arr, int low, int high) {

        // Case 1: Only one element
        if (low == high) {
            return new int[]{arr[low], arr[low]};
        }

        // Case 2: Only two elements
        if (high == low + 1) {

            comparisons++;

            if (arr[low] < arr[high]) {
                return new int[]{arr[low], arr[high]};
            } else {
                return new int[]{arr[high], arr[low]};
            }
        }

        // Divide
        int mid = low + (high - low) / 2;

        int[] left = findMaxMin(arr, low, mid);
        int[] right = findMaxMin(arr, mid + 1, high);

        // Combine
        int min = Math.min(left[0], right[0]);
        int max = Math.max(left[1], right[1]);

        comparisons += 2;

        return new int[]{min, max};
    }

    public static void main(String[] args) {

        int[] arr = {12, 5, 8, 20, 3, 15, 25, 10};

        long startTime = System.nanoTime();

        int[] result = findMaxMin(arr, 0, arr.length - 1);

        long endTime = System.nanoTime();

        System.out.println("Minimum: " + result[0]);
        System.out.println("Maximum: " + result[1]);
        System.out.println("Comparisons: " + comparisons);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }
}
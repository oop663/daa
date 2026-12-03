public class majority {

    // Simple Counting Approach
    static int majoritySimple(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < n; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > n / 2) {
                return arr[i];
            }
        }

        return -1;
    }

    // Count frequency of an element
    static int count(int[] arr, int key, int low, int high) {

        int count = 0;

        for (int i = low; i <= high; i++) {

            if (arr[i] == key) {
                count++;
            }
        }

        return count;
    }

    // Divide and Conquer Approach
    static int majorityDivide(int[] arr, int low, int high) {

        if (low > high) {
            return -1;
        }

        if (low == high) {
            return arr[low];
        }

        int mid = low + (high - low) / 2;

        int left = majorityDivide(arr, low, mid);
        int right = majorityDivide(arr, mid + 1, high);

        if (left == right) {
            return left;
        }

        int leftCount = count(arr, left, low, high);
        int rightCount = count(arr, right, low, high);

        int size = high - low + 1;

        if (leftCount > size / 2) {
            return left;
        }

        if (rightCount > size / 2) {
            return right;
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {2, 2, 1, 1, 2, 2, 2};

        // Simple Counting Approach
        long startTime = System.nanoTime();

        int simple = majoritySimple(arr);

        long endTime = System.nanoTime();

        System.out.println("Simple Counting: " + simple);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");

        // Divide and Conquer Approach
        startTime = System.nanoTime();

        int divide = majorityDivide(arr, 0, arr.length - 1);

        endTime = System.nanoTime();

        System.out.println("Divide and Conquer: " + divide);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }
}
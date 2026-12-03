import java.util.Scanner;

public class binary {

    // Iterative Approach
    static int binaryIterative(int[] arr, int key) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                return mid;
            }

            else if (arr[mid] < key) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return -1;
    }

    // Recursive Approach
    static int binaryRecursive(int[] arr, int low,
                               int high, int key) {

        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] == key) {
            return mid;
        }

        else if (arr[mid] < key) {
            return binaryRecursive(arr, mid + 1, high, key);
        }

        else {
            return binaryRecursive(arr, low, mid - 1, key);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        // Iterative Performance
        long startTime = System.nanoTime();

        int iterative = binaryIterative(arr, key);

        long endTime = System.nanoTime();

        System.out.println("Iterative Result: " + iterative);
        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");

        // Recursive Performance
        startTime = System.nanoTime();

        int recursive = binaryRecursive(arr, 0, n - 1, key);

        endTime = System.nanoTime();

        System.out.println("Recursive Result: " + recursive);
        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");

        sc.close();
    }
}
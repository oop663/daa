import java.util.Arrays;

public class insertion {

    static void insertionSort(int[] arr) {

        int n = arr.length;
        int comparisons = 0;
        int shifts = 0;

        for (int i = 1; i < n; i++) {

            int key = arr[i];
            int j = i - 1;

            while (j >= 0) {

                comparisons++;

                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }

            arr[j + 1] = key;
        }

        System.out.println("Sorted Array: " 
                           + Arrays.toString(arr));
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Shifts: " + shifts);
    }

    public static void main(String[] args) {

        int[] best = {10, 20, 30, 40, 50};
        int[] average = {30, 10, 50, 20, 40};
        int[] worst = {50, 40, 30, 20, 10};

        System.out.println("Best Case:");
        insertionSort(best);

        System.out.println("\nAverage Case:");
        insertionSort(average);

        System.out.println("\nWorst Case:");
        insertionSort(worst);
    }
}
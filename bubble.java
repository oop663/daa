import java.util.Random;

public class bubble {

    static void bubbleSort(int[] arr) {

        int n = arr.length;
        int comparisons = 0;
        int swaps = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                comparisons++;

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                    swapped = true;
                }
            }

            if (swapped == false) {
                break;
            }
        }

        long endTime = System.nanoTime();

        System.out.println("Input Size: " + n);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
        System.out.println("Execution Time: " 
                + (endTime - startTime) + " ns");
        System.out.println();
    }

    public static void main(String[] args) {

        int[] sizes = {10, 100, 1000, 5000};

        Random random = new Random();

        for (int n : sizes) {

            int[] best = new int[n];
            int[] average = new int[n];
            int[] worst = new int[n];

            for (int i = 0; i < n; i++) {

                best[i] = i;
                average[i] = random.nextInt(n);
                worst[i] = n - i;
            }

            System.out.println("Best Case:");
            bubbleSort(best);

            System.out.println("Average Case Sample:");
            bubbleSort(average);

            System.out.println("Worst Case:");
            bubbleSort(worst);
        }
    }
}
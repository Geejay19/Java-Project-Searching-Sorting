// Sorts lists of size n, 2n, ..., 10n.
// Prints how many comparisons and how many milliseconds each algorithm used.

import java.util.Arrays;
import java.util.Random;

public class PerformanceTester {

    private static final int BASE_N = 1000;
    private static final int STEPS = 10;

    private static final String[] NAMES = {
            "bubbleSort",
            "insertionSort",
            "mergeSort",
            "quickSort",
            "selectionSort"
    };

    public static void run() {
        int[] sizes = new int[STEPS];
        for (int i = 0; i < STEPS; i++) {
            sizes[i] = BASE_N * (i + 1);
        }

        long[][] comparisons = new long[NAMES.length][STEPS];
        long[][] millis = new long[NAMES.length][STEPS];
        Random random = new Random();

        for (int s = 0; s < STEPS; s++) {
            SortItem[] original = randomData(sizes[s], random);
            for (int a = 0; a < NAMES.length; a++) {
                SortItem[] copy = Arrays.copyOf(original, original.length);
                SortItem.resetComparisons();
                long start = System.nanoTime();
                sortWith(NAMES[a], copy);
                long elapsed = System.nanoTime() - start;
                comparisons[a][s] = SortItem.getComparisons();
                millis[a][s] = elapsed / 1_000_000L;
            }
        }

        System.out.printf("%-35s", "");
        for (int size : sizes) {
            System.out.printf("%-20d", size);
        }
        System.out.println();

        for (int a = 0; a < NAMES.length; a++) {
            System.out.printf("%-35s", NAMES[a] + ",random,comparisons");
            for (int s = 0; s < STEPS; s++) {
                System.out.printf("%-20d", comparisons[a][s]);
            }
            System.out.println();

            System.out.printf("%-35s", NAMES[a] + ",random,ms");
            for (int s = 0; s < STEPS; s++) {
                System.out.printf("%-20d", millis[a][s]);
            }
            System.out.println();
        }
    }

    private static SortItem[] randomData(int size, Random random) {
        SortItem[] data = new SortItem[size];
        for (int i = 0; i < size; i++) {
            data[i] = new SortItem(random.nextInt());
        }
        return data;
    }

    private static void sortWith(String name, SortItem[] data) {
        if (name.equals("bubbleSort")) {
            BubbleSort.sort(data);
        } else if (name.equals("insertionSort")) {
            InsertionSort.sort(data);
        } else if (name.equals("mergeSort")) {
            MergeSort.sort(data);
        } else if (name.equals("quickSort")) {
            QuickSort.sort(data);
        } else if (name.equals("selectionSort")) {
            SelectionSort.sort(data);
        }
    }
}

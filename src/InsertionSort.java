// O(n^2). Takes the next item and inserts it into the already sorted left part.
// Only comparisons between two data items are counted.

public class InsertionSort {

    public static void sort(SortItem[] data) {
        for (int i = 1; i < data.length; i++) {
            SortItem key = data[i];
            int j = i - 1;
            while (j >= 0 && data[j].compareTo(key) > 0) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }
}

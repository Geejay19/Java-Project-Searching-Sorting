// O(n^2). Neighbour items are compared and swapped.
// Every pass is done, so the comparison count is always n*(n-1)/2.

public class BubbleSort {

    public static void sort(SortItem[] data) {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (data[j].compareTo(data[j + 1]) > 0) {
                    swap(data, j, j + 1);
                }
            }
        }
    }

    private static void swap(SortItem[] data, int i, int j) {
        SortItem temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}

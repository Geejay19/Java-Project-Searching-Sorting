// O(n^2). Finds the smallest remaining item and puts it in its place.
// The comparison count is always n*(n-1)/2.

public class SelectionSort {

    public static void sort(SortItem[] data) {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (data[j].compareTo(data[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            swap(data, i, minIndex);
        }
    }

    private static void swap(SortItem[] data, int i, int j) {
        SortItem temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}

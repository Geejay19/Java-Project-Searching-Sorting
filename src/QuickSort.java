// O(n log n) on random data. A random pivot is used so one unlucky order
// does not force the slow n^2 case.

public class QuickSort {

    public static void sort(SortItem[] data) {
        sort(data, 0, data.length - 1);
    }

    private static void sort(SortItem[] data, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(data, low, high);
        sort(data, low, pivotIndex - 1);
        sort(data, pivotIndex + 1, high);
    }

    private static int partition(SortItem[] data, int low, int high) {
        int randomIndex = low + (int) (Math.random() * (high - low + 1));
        swap(data, randomIndex, high);
        SortItem pivot = data[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (data[j].compareTo(pivot) < 0) {
                swap(data, i, j);
                i++;
            }
        }
        swap(data, i, high);
        return i;
    }

    private static void swap(SortItem[] data, int a, int b) {
        SortItem temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }
}

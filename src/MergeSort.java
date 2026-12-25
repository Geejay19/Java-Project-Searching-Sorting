// O(n log n). Splits the list in half, sorts both halves, then merges them.

public class MergeSort {

    public static void sort(SortItem[] data) {
        if (data.length < 2) {
            return;
        }
        SortItem[] aux = new SortItem[data.length];
        sort(data, aux, 0, data.length - 1);
    }

    private static void sort(SortItem[] data, SortItem[] aux, int low, int high) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        sort(data, aux, low, mid);
        sort(data, aux, mid + 1, high);
        merge(data, aux, low, mid, high);
    }

    private static void merge(SortItem[] data, SortItem[] aux, int low, int mid, int high) {
        for (int k = low; k <= high; k++) {
            aux[k] = data[k];
        }
        int i = low;
        int j = mid + 1;
        for (int k = low; k <= high; k++) {
            if (i > mid) {
                data[k] = aux[j++];
            } else if (j > high) {
                data[k] = aux[i++];
            } else if (aux[i].compareTo(aux[j]) <= 0) {
                data[k] = aux[i++];
            } else {
                data[k] = aux[j++];
            }
        }
    }
}

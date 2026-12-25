// One value used by the sorting algorithms.
// compareTo counts every comparison of two data items.
// The counter is static, so it is shared by all SortItem objects.

public class SortItem implements Comparable<SortItem> {

    private static long comparisons = 0;

    private final long value;

    public SortItem(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    public static void resetComparisons() {
        comparisons = 0;
    }

    public static long getComparisons() {
        return comparisons;
    }

    @Override
    public int compareTo(SortItem other) {
        comparisons++;
        if (this.value < other.value) {
            return -1;
        }
        if (this.value > other.value) {
            return 1;
        }
        return 0;
    }
}

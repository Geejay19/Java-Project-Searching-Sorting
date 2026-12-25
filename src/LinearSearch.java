// Walks the list from left to right. Stops when the value is found.

public class LinearSearch {

    public static boolean contains(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return true;
            }
        }
        return false;
    }
}

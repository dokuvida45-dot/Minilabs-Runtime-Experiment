public class MiniLab2_SearchComparison {
    public static int linearSearchComparisons(int[] a, int key) {
        int comparisons = 0;
        for (int i = 0; i < a.length; i++) {
            comparisons++;
            if (a[i] == key) {
                return comparisons;
            }
        }
        return comparisons;
    }

    public static int binarySearchComparisons(int[] a, int key) {
        int low = 0;
        int high = a.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            if (a[mid] == key) {
                return comparisons;
            } else if (a[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return comparisons;
    }

    public static void main(String[] args) {
        int[] sorted = {3, 6, 9, 12, 15, 18, 21, 24, 27, 30, 33, 36, 39, 42, 45, 48};
        int[] keys = {3, 24, 48, 100};

        System.out.println("key,linear_comparisons,binary_comparisons");
        for (int key : keys) {
            int linear = linearSearchComparisons(sorted, key);
            int binary = binarySearchComparisons(sorted, key);
            System.out.printf("%d,%d,%d%n", key, linear, binary);
        }
    }
}
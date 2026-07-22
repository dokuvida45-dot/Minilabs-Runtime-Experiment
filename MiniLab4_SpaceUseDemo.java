import java.util.Arrays;

public class MiniLab4_SpaceUseDemo {
    // O(1) auxiliary space: uses only a few variables beyond the input array.
    public static long sumWithConstantExtraSpace(int[] a) {
        long sum = 0;
        for (int value : a) {
            sum += value;
        }
        return sum;
    }

    // O(n) auxiliary space: creates a new array whose size grows with input size.
    public static int[] buildPrefixSums(int[] a) {
        int[] prefix = new int[a.length];
        if (a.length == 0) {
            return prefix;
        }
        prefix[0] = a[0];
        for (int i = 1; i < a.length; i++) {
            prefix[i] = prefix[i - 1] + a[i];
        }
        return prefix;
    }

    public static void main(String[] args) {
        int[] values = {2, 4, 6, 8, 10};
        System.out.println("Input array = " + Arrays.toString(values));
        System.out.println("Sum = " + sumWithConstantExtraSpace(values));
        System.out.println("Prefix sums = " + Arrays.toString(buildPrefixSums(values)));
        System.out.println("Expected analysis: sum method uses O(1) auxiliary space; prefix method uses O(n) auxiliary space.");
    }
}
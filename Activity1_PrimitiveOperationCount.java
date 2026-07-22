public class Activity1_PrimitiveOperationCount {
    public static int sumArray(int[] a) {
        int sum = 0;                    // 1 assignment
        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];           // repeated n times
        }
        return sum;                     // 1 return
    }

    public static int countComparisonsInLinearSearch(int[] a, int key) {
        int comparisons = 0;
        for (int i = 0; i < a.length; i++) {
            comparisons++;
            if (a[i] == key) {
                return comparisons;
            }
        }
        return comparisons;
    }

    public static void main(String[] args) {
        int[] values = {7, 12, 5, 9, 21};
        System.out.println("Sum = " + sumArray(values));
        System.out.println("Comparisons when key is first = " + countComparisonsInLinearSearch(values, 7));
        System.out.println("Comparisons when key is middle = " + countComparisonsInLinearSearch(values, 5));
        System.out.println("Comparisons when key is absent = " + countComparisonsInLinearSearch(values, 99));
    }
}
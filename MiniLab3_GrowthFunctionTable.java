public class MiniLab3_GrowthFunctionTable {
    public static void main(String[] args) {
        int[] sizes = {10, 100, 1_000, 10_000, 100_000};
        System.out.println("n,log2n,n,nlog2n,n^2");
        for (int n : sizes) {
            double log2n = Math.log(n) / Math.log(2);
            double nlog2n = n * log2n;
            double n2 = (double) n * n;
            System.out.printf("%d,%.2f,%d,%.2f,%.0f%n", n, log2n, n, nlog2n, n2);
        }
    }
}

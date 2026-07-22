import java.util.Random;

public class MiniLab1_RuntimeExperiment {
    private static final Random RAND = new Random(204);

    public static int[] generateArray(int n) {
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = RAND.nextInt(1_000_000);
        }

        return a;
    }

    public static long sumArray(int[] a) {
        long sum = 0;

        for (int value : a) {
            sum += value;
        }

        return sum;
    }

    private static volatile long sink = 0;

    public static long timeSumArray(int[] a, int repetitions) {
        long start = System.nanoTime();
        long total = 0;

        for (int r = 0; r < repetitions; r++) {
            total += sumArray(a);
        }

        long end = System.nanoTime();

        sink = total;

        return end - start;
    }

    public static void main(String[] args) {
        int[] sizes = {
            10_000,
            100_000,
            1_000_000,
            5_000_000
        };

        int repetitions = 50;

        System.out.println(
            "n,repetitions,trial1_ns,trial2_ns,trial3_ns," +
            "average_ns,average_per_pass_ns"
        );

        for (int n : sizes) {
            int[] a = generateArray(n);

            // Warm-up reduces first-run JVM effects.
            for (int i = 0; i < 8; i++) {
                timeSumArray(a, repetitions);
            }

            long t1 = timeSumArray(a, repetitions);
            long t2 = timeSumArray(a, repetitions);
            long t3 = timeSumArray(a, repetitions);

            long avg = (t1 + t2 + t3) / 3;

            System.out.printf(
                "%d,%d,%d,%d,%d,%d,%d%n",
                n,
                repetitions,
                t1,
                t2,
                t3,
                avg,
                avg / repetitions
            );
        }
    }
}
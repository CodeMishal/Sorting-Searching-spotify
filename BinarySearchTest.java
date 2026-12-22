import java.io.*;

/**
 * Binary search on a SORTED file (default: sorted_merge.csv).
 * Time includes reading the sorted file.
 * Usage: java BinarySearchTest [value1 value2 ...]
 */
public class BinarySearchTest {

    // returns index of key, or -1 if not found
    static int binarySearch(Common.Row[] a, long key) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid].key == key) return mid;
            if (a[mid].key < key) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) throws IOException {
        String file = "sorted_merge.csv";

        long start = System.nanoTime();
        Common.Row[] rows = Common.readRows(file, Integer.MAX_VALUE);   // reading included in time
        long afterRead = System.nanoTime();

        long[] targets;
        if (args.length > 0) {
            targets = new long[args.length];
            for (int i = 0; i < args.length; i++) targets[i] = Long.parseLong(args[i]);
        } else {
            int n = rows.length;
            targets = new long[]{ rows[0].key, rows[n / 4].key, rows[n / 2].key, rows[n - 1].key, -1 };
        }

        System.out.println("Rows read from " + file + ": " + rows.length);
        for (long t : targets) {
            long s = System.nanoTime();
            int idx = binarySearch(rows, t);
            long e = System.nanoTime();
            if (idx >= 0) System.out.println("Value " + t + " FOUND at index " + idx + "  (" + (e - s) + " ns)");
            else          System.out.println("Value " + t + " NOT FOUND  (" + (e - s) + " ns)");
        }
        long end = System.nanoTime();

        System.out.printf("Reading time: %.4f s%n", (afterRead - start) / 1e9);
        Common.report("Binary Search (incl. file read)", rows.length, end - start, null);
    }
}

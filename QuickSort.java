import java.io.*;

public class QuickSort {
    static void sort(Common.Row[] a) {
        quickSort(a, 0, a.length - 1);
    }

    // Hoare partition with middle pivot (handles many duplicate values well)
    static void quickSort(Common.Row[] a, int lo, int hi) {
        while (lo < hi) {
            long pivot = a[(lo + hi) >>> 1].key;
            int i = lo, j = hi;
            while (i <= j) {
                while (a[i].key < pivot) i++;
                while (a[j].key > pivot) j--;
                if (i <= j) {
                    Common.Row t = a[i]; a[i] = a[j]; a[j] = t;
                    i++; j--;
                }
            }
            // recurse on the smaller part, loop on the bigger (avoids deep recursion)
            if (j - lo < hi - i) { quickSort(a, lo, j); lo = i; }
            else                 { quickSort(a, i, hi); hi = j; }
        }
    }

    public static void main(String[] args) throws IOException {
        Common.Row[] rows = Common.readRows(Common.parseLimit(args));
        System.out.println("Rows read: " + rows.length);

        long start = System.nanoTime();
        sort(rows);
        long end = System.nanoTime();

        Common.writeSorted("sorted_quick.csv", rows);
        Common.report("Quick Sort", rows.length, end - start, "sorted_quick.csv");
    }
}

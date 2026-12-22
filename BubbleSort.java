import java.io.*;

public class BubbleSort {
    static void sort(Common.Row[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (a[j].key > a[j + 1].key) {
                    Common.Row t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                    swapped = true;
                }
            }
            if (!swapped) break;   // already sorted
        }
    }

    public static void main(String[] args) throws IOException {
        Common.Row[] rows = Common.readRows(Common.parseLimit(args));
        System.out.println("Rows read: " + rows.length);

        long start = System.nanoTime();
        sort(rows);
        long end = System.nanoTime();

        Common.writeSorted("sorted_bubble.csv", rows);
        Common.report("Bubble Sort", rows.length, end - start, "sorted_bubble.csv");
    }
}

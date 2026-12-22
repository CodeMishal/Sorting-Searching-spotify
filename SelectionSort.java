import java.io.*;

public class SelectionSort {
    static void sort(Common.Row[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++)
                if (a[j].key < a[min].key) min = j;
            Common.Row t = a[min]; a[min] = a[i]; a[i] = t;
        }
    }

    public static void main(String[] args) throws IOException {
        Common.Row[] rows = Common.readRows(Common.parseLimit(args));
        System.out.println("Rows read: " + rows.length);

        long start = System.nanoTime();
        sort(rows);
        long end = System.nanoTime();

        Common.writeSorted("sorted_selection.csv", rows);
        Common.report("Selection Sort", rows.length, end - start, "sorted_selection.csv");
    }
}

import java.io.*;

public class InsertionSort {
    static void sort(Common.Row[] a) {
        for (int i = 1; i < a.length; i++) {
            Common.Row cur = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].key > cur.key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = cur;
        }
    }

    public static void main(String[] args) throws IOException {
        Common.Row[] rows = Common.readRows(Common.parseLimit(args));
        System.out.println("Rows read: " + rows.length);

        long start = System.nanoTime();
        sort(rows);
        long end = System.nanoTime();

        Common.writeSorted("sorted_insertion.csv", rows);
        Common.report("Insertion Sort", rows.length, end - start, "sorted_insertion.csv");
    }
}

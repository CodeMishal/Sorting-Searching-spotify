import java.io.*;

public class MergeSort {
    static void sort(Common.Row[] a) {
        Common.Row[] tmp = new Common.Row[a.length];
        mergeSort(a, tmp, 0, a.length - 1);
    }

    static void mergeSort(Common.Row[] a, Common.Row[] tmp, int lo, int hi) {
        if (lo >= hi) return;
        int mid = (lo + hi) >>> 1;
        mergeSort(a, tmp, lo, mid);
        mergeSort(a, tmp, mid + 1, hi);
        merge(a, tmp, lo, mid, hi);
    }

    static void merge(Common.Row[] a, Common.Row[] tmp, int lo, int mid, int hi) {
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi)
            tmp[k++] = (a[i].key <= a[j].key) ? a[i++] : a[j++];
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi)  tmp[k++] = a[j++];
        for (k = lo; k <= hi; k++) a[k] = tmp[k];
    }

    public static void main(String[] args) throws IOException {
        Common.Row[] rows = Common.readRows(Common.parseLimit(args));
        System.out.println("Rows read: " + rows.length);

        long start = System.nanoTime();
        sort(rows);
        long end = System.nanoTime();

        Common.writeSorted("sorted_merge.csv", rows);
        Common.report("Merge Sort", rows.length, end - start, "sorted_merge.csv");
    }
}

import java.io.*;

public class HeapSort {
    static void sort(Common.Row[] a) {
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(a, n, i);   // build max heap
        for (int end = n - 1; end > 0; end--) {
            Common.Row t = a[0]; a[0] = a[end]; a[end] = t;      // move max to end
            heapify(a, end, 0);
        }
    }

    static void heapify(Common.Row[] a, int n, int i) {
        while (true) {
            int largest = i, l = 2 * i + 1, r = 2 * i + 2;
            if (l < n && a[l].key > a[largest].key) largest = l;
            if (r < n && a[r].key > a[largest].key) largest = r;
            if (largest == i) return;
            Common.Row t = a[i]; a[i] = a[largest]; a[largest] = t;
            i = largest;
        }
    }

    public static void main(String[] args) throws IOException {
        Common.Row[] rows = Common.readRows(Common.parseLimit(args));
        System.out.println("Rows read: " + rows.length);

        long start = System.nanoTime();
        sort(rows);
        long end = System.nanoTime();

        Common.writeSorted("sorted_heap.csv", rows);
        Common.report("Heap Sort", rows.length, end - start, "sorted_heap.csv");
    }
}

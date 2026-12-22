import java.io.*;

/**
 * Binary Search Tree on the duration_ms column.
 * Builds the tree from the ORIGINAL (unsorted) data.csv, then searches values.
 * Usage: java BSTSearch [rowLimit] [value1 value2 ...]
 */
public class BSTSearch {

    static class Node {
        long key; int count = 1; Node left, right;
        Node(long k) { key = k; }
    }

    static Node root;
    static int size = 0;

    // iterative insert (avoids stack overflow); duplicates just increase count
    static void insert(long key) {
        if (root == null) { root = new Node(key); size++; return; }
        Node cur = root;
        while (true) {
            if (key == cur.key) { cur.count++; return; }
            if (key < cur.key) {
                if (cur.left == null) { cur.left = new Node(key); size++; return; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = new Node(key); size++; return; }
                cur = cur.right;
            }
        }
    }

    static Node search(long key) {
        Node cur = root;
        while (cur != null) {
            if (key == cur.key) return cur;
            cur = (key < cur.key) ? cur.left : cur.right;
        }
        return null;
    }

    static int height(Node n) {
        if (n == null) return 0;
        // iterative level-order count to avoid deep recursion
        java.util.ArrayDeque<Node> q = new java.util.ArrayDeque<>();
        q.add(n); int h = 0;
        while (!q.isEmpty()) {
            int level = q.size(); h++;
            while (level-- > 0) {
                Node x = q.poll();
                if (x.left != null) q.add(x.left);
                if (x.right != null) q.add(x.right);
            }
        }
        return h;
    }

    public static void main(String[] args) throws IOException {
        int limit = Common.parseLimit(args);
        int firstTarget = (args.length > 0 && limit != Integer.MAX_VALUE) ? 1 : 0;

        Common.Row[] rows = Common.readRows(limit);
        System.out.println("Rows read: " + rows.length);

        long start = System.nanoTime();
        for (Common.Row r : rows) insert(r.key);
        long built = System.nanoTime();
        System.out.println("Unique keys in tree: " + size + ", tree height: " + height(root));
        System.out.printf("Tree build time: %.4f s%n", (built - start) / 1e9);

        long[] targets;
        if (args.length > firstTarget) {
            targets = new long[args.length - firstTarget];
            for (int i = firstTarget; i < args.length; i++) targets[i - firstTarget] = Long.parseLong(args[i]);
        } else {
            int n = rows.length;
            targets = new long[]{ rows[0].key, rows[n / 4].key, rows[n / 2].key, rows[n - 1].key, -1 };
        }

        long sStart = System.nanoTime();
        for (long t : targets) {
            long s = System.nanoTime();
            Node f = search(t);
            long e = System.nanoTime();
            if (f != null) System.out.println("Value " + t + " FOUND (appears " + f.count + " times)  (" + (e - s) + " ns)");
            else           System.out.println("Value " + t + " NOT FOUND  (" + (e - s) + " ns)");
        }
        long end = System.nanoTime();
        System.out.printf("Search time (all values): %.6f s%n", (end - sStart) / 1e9);
        Common.report("BST (build + search)", rows.length, end - start, null);
    }
}

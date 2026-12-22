import java.io.*;
import java.util.*;

/** Shared helper code: CSV reading, writing, timing report. */
public class Common {

    public static final String INPUT_FILE = "data.csv";
    public static final String COLUMN = "duration_ms";   // integer column used for sort/search

    public static String header;
    public static int colIndex = -1;

    /** One CSV record: the numeric key + the full original line. */
    public static class Row {
        public long key;
        public String line;
        public Row(long key, String line) { this.key = key; this.line = line; }
    }

    // Splits a CSV line, ignoring commas that are inside quotes.
    static String[] splitCSV(String line) {
        List<String> parts = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') { inQuotes = !inQuotes; sb.append(c); }
            else if (c == ',' && !inQuotes) { parts.add(sb.toString()); sb.setLength(0); }
            else sb.append(c);
        }
        parts.add(sb.toString());
        return parts.toArray(new String[0]);
    }

    /** Reads up to 'limit' rows from the CSV file. */
    public static Row[] readRows(String file, int limit) throws IOException {
        List<Row> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            header = br.readLine();
            String[] cols = splitCSV(header);
            colIndex = -1;
            for (int i = 0; i < cols.length; i++)
                if (cols[i].trim().equals(COLUMN)) colIndex = i;
            if (colIndex == -1) {
                System.out.println("ERROR: column '" + COLUMN + "' not found in " + file);
                System.exit(1);
            }
            String line;
            while ((line = br.readLine()) != null && list.size() < limit) {
                try {
                    String[] p = splitCSV(line);
                    list.add(new Row(Long.parseLong(p[colIndex].trim()), line));
                } catch (Exception e) { /* skip bad line */ }
            }
        }
        return list.toArray(new Row[0]);
    }

    public static Row[] readRows(int limit) throws IOException {
        return readRows(INPUT_FILE, limit);
    }

    public static void writeSorted(String file, Row[] rows) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
            pw.println(header);
            for (Row r : rows) pw.println(r.line);
        }
    }

    /** First argument = number of rows to use (default: all rows). */
    public static int parseLimit(String[] args) {
        if (args.length > 0) {
            try { return Integer.parseInt(args[0]); } catch (Exception e) { }
        }
        return Integer.MAX_VALUE;
    }

    /** Prints the timing and appends it to results.txt for the report. */
    public static void report(String name, int n, long nanos, String outFile) {
        double sec = nanos / 1_000_000_000.0;
        String msg = String.format("%s | rows = %d | time = %.4f seconds", name, n, sec);
        System.out.println(msg);
        if (outFile != null) System.out.println("Sorted file saved: " + outFile);
        try (PrintWriter pw = new PrintWriter(new FileWriter("results.txt", true))) {
            pw.println(msg);
        } catch (IOException e) { }
    }
}

SPOTIFY PROJECT - Sorting & Searching
=====================================
1. Put data.csv (Spotify dataset) in THIS folder.
2. Open this folder in VS Code (File > Open Folder).
3. Open a terminal in VS Code (Ctrl + `) and run:

   javac *.java

SORTING (optional number = how many rows to use; no number = all rows)
   java MergeSort            <- run this FIRST (needed for binary search)
   java QuickSort
   java HeapSort
   java BubbleSort 10000     <- test on 10000 rows first!
   java SelectionSort 10000
   java InsertionSort 10000
   (then run them without the number for the full dataset; they are slow)

SEARCHING
   java BinarySearchTest            (uses sorted_merge.csv)
   java BinarySearchTest 200000     (search your own value)
   java BSTSearch
   java BSTSearch 50000             (limit rows)

All timings are also appended to results.txt (use them in your report).
Sort column: duration_ms (change COLUMN in Common.java to use another integer column).

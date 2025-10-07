Algorithms: insertionSort, selectionSort, mergeSort, quickSort
- Sizes: 10, 100, 1,000, 10,000, 100,000, 1,000,000
- Number of times tested: 2 (each size)

For each size, here is what i did through the sorting algorithm:
- Make a random IntArray.
- Copy it once per algorithm.
- Time the sorting 
- Repeat 2 times

Here are my results in milliseconds (ms):
size, insertionSort_ms, selectionSort_ms, mergeSort_ms, quickSort_ms
10,     0.333,              0.000,             0.000,        0.000
100,    0.000,              0.000,             0.000,        0.000
1000,   0.667,              1.333,             0.000,        0.000
10000,  25.000,             40.667,            1.333,        0.667
100000, 751.333,            3060.333,          14.667,       10.000
1000000, 177508.667,        3864967.333,       340.333,      237.000

analysis of results:

As the data shows, QuickSort for general random data is comparably faster with smaller data sizes.

MergeSort comes a close second but still works well with large n values

Insertion and Selection are only good sort algorithms for very small values of data. 
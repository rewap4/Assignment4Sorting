package org.example


fun swap(array: IntArray, i: Int, j: Int) {
    if (i != j) {
        val temp = array[i]
        array[i] = array[j]
        array[j] = temp
    }
}

//
// Insertion sort
// Time: best Θ(n), worst case Θ(n^2)
//
fun insertionSort(array: IntArray) {
    var i = 1
    while (i < array.size) {
        val value = array[i]
        var pos = i - 1
        while (pos >= 0 && array[pos] > value) {
            array[pos + 1] = array[pos]
            pos--
        }
        array[pos + 1] = value
        i++
    }
}

//
// Selection Sort (not stable)
// Time: Θ(n^2)
//
fun selectionSort(array: IntArray) {
    var start = 0
    while (start < array.size - 1) {
        var minIndex = start
        var scan = start + 1
        while (scan < array.size) {
            if (array[scan] < array[minIndex]) {
                minIndex = scan
            }
            scan++
        }
        swap(array, start, minIndex)
        start++
    }
}

//
// Merge Sort
// Time: Θ(n log n)
//
fun mergeSort(array: IntArray) {
    if (array.size <= 1) return
    val buffer = IntArray(array.size)
    mergeSortRange(array, buffer, 0, array.size)
}

fun mergeSortRange(array: IntArray, buffer: IntArray, start: Int, endExclusive: Int) {
    if (endExclusive - start <= 1) return

    val mid = (start + endExclusive) / 2
    mergeSortRange(array, buffer, start, mid)
    mergeSortRange(array, buffer, mid, endExclusive)

    var left = start
    var right = mid
    var write = start

    while (left < mid && right < endExclusive) {
        if (array[left] <= array[right]) {
            buffer[write] = array[left]
            left++
        } else {
            buffer[write] = array[right]
            right++
        }
        write++
    }

    while (left < mid) {
        buffer[write] = array[left]
        left++
        write++
    }
    while (right < endExclusive) {
        buffer[write] = array[right]
        right++
        write++
    }

    var i = start
    while (i < endExclusive) {
        array[i] = buffer[i]
        i++
    }
}

//
// Quick Sort
// Time: best/avg Θ(n log n), worst Θ(n^2)
//
fun quickSort(array: IntArray) {
    if (array.size <= 1) return
    quickSortRange(array, 0, array.size - 1)
}

fun quickSortRange(array: IntArray, left: Int, right: Int) {
    if (left >= right) return
    val pivotIndex = partition(array, left, right)
    quickSortRange(array, left, pivotIndex - 1)
    quickSortRange(array, pivotIndex + 1, right)
}

fun partition(array: IntArray, left: Int, right: Int): Int {
    val pivotValue = array[right]
    var smallEnd = left

    var scan = left
    while (scan < right) {
        if (array[scan] <= pivotValue) {
            swap(array, smallEnd, scan)
            smallEnd++
        }
        scan++
    }
    swap(array, smallEnd, right)
    return smallEnd
}


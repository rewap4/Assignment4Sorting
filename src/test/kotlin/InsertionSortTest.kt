package org.example

import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Test



class InertionSortTest {
    @Test
    fun swap() {
            val a = intArrayOf(10, 20, 30)
            swap(a, 0, 2)
            assertArrayEquals(intArrayOf(30, 20, 10), a)

            val b = intArrayOf(1, 2, 3)
            swap(b, 1, 1) // no-op
            assertArrayEquals(intArrayOf(1, 2, 3), b)
    }

    @Test
    fun insertionSort() {
        var a = intArrayOf()
        insertionSort(a)
        assertArrayEquals(intArrayOf(), a)

        a = intArrayOf(1)
        insertionSort(a)
        assertArrayEquals(intArrayOf(1), a)

        a = intArrayOf(3, 2, 1)
        insertionSort(a)
        assertArrayEquals(intArrayOf(1, 2, 3), a)

        a = intArrayOf(5, -1, 5, 0, -1)
        insertionSort(a)
        assertArrayEquals(intArrayOf(-1, -1, 0, 5, 5), a)
    }

    @Test
    fun selectionSort() {
        var a = intArrayOf()
        selectionSort(a)
        assertArrayEquals(intArrayOf(), a)

        a = intArrayOf(1)
        selectionSort(a)
        assertArrayEquals(intArrayOf(1), a)

        a = intArrayOf(3, 2, 1)
        selectionSort(a)
        assertArrayEquals(intArrayOf(1, 2, 3), a)

        a = intArrayOf(5, -1, 5, 0, -1)
        selectionSort(a)
        assertArrayEquals(intArrayOf(-1, -1, 0, 5, 5), a)
    }

    @Test
    fun mergeSort() {
        var a = intArrayOf()
        mergeSort(a)
        assertArrayEquals(intArrayOf(), a)

        a = intArrayOf(1)
        mergeSort(a)
        assertArrayEquals(intArrayOf(1), a)

        a = intArrayOf(3, 2, 1)
        mergeSort(a)
        assertArrayEquals(intArrayOf(1, 2, 3), a)

        a = intArrayOf(5, -1, 5, 0, -1)
        mergeSort(a)
        assertArrayEquals(intArrayOf(-1, -1, 0, 5, 5), a)
    }

    @Test
    fun quickSort() {
        var a = intArrayOf()
        quickSort(a)
        assertArrayEquals(intArrayOf(), a)

        a = intArrayOf(1)
        quickSort(a)
        assertArrayEquals(intArrayOf(1), a)

        a = intArrayOf(3, 2, 1)
        quickSort(a)
        assertArrayEquals(intArrayOf(1, 2, 3), a)

        a = intArrayOf(5, -1, 5, 0, -1)
        quickSort(a)
        assertArrayEquals(intArrayOf(-1, -1, 0, 5, 5), a)
    }


}
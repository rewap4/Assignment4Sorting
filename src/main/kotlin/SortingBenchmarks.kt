package org.example

import kotlin.random.Random
import kotlin.time.measureTime


fun main() {
    val sizes = intArrayOf(10, 100, 1_000, 10_000, 100_000, 1_000_000)
    val trials = 3

    val algoNames = arrayOf("insertionSort", "selectionSort", "mergeSort", "quickSort")
    val algos = arrayOf<(IntArray) -> Unit>(
        { a -> insertionSort(a) },
        { a -> selectionSort(a) },
        { a -> mergeSort(a) },
        { a -> quickSort(a) }
    )

    println("size, insertionSort_ms, selectionSort_ms, mergeSort_ms, quickSort_ms")

    for (size in sizes) {
        val sumsMs = DoubleArray(algoNames.size) { 0.0 }

        for (t in 1..trials) {
            val rnd = Random(1234 + size * 31 + t)
            val base = IntArray(size) { rnd.nextInt(1_000_000) }
            for (i in algoNames.indices) {
                val a = base.copyOf()
                val d = measureTime { algos[i](a) }
                sumsMs[i] += d.inWholeMilliseconds.toDouble()
            }
        }

        val avgs = DoubleArray(algoNames.size) { i -> sumsMs[i] / trials }
        println((listOf(size.toString()) + avgs.map { "%.3f".format(it) }).joinToString(", "))
    }
}

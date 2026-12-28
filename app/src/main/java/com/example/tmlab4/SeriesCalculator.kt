package com.example.tmlab4

import kotlin.math.pow

fun calculate(x: Double, n: Int): Double {
    var sum = 0.0

    for (i in 0..n) {
        sum += 1.0 / ((2*i+1) * x.pow(2*i+1))
    }

    return 2 * sum
}

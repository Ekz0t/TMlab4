package com.example.tmlab4

import org.junit.Assert.assertEquals
import org.junit.Test
import kotlin.math.ln

class SeriesCalculatorTest {
    @Test fun firstTerm() {
        assertEquals(1.0, calculate(2.0, 0), 0.0)
    }

    @Test fun twoTerms() {
        assertEquals(1 + 1.0/12, calculate(2.0, 1), 1e-14)
    }

    @Test fun positiveX() {
        assertEquals(ln(3.0), calculate(2.0, 30), 1e-14)
    }

    @Test fun negativeX() {
        assertEquals(-ln(3.0), calculate(-2.0, 30), 1e-14)
    }
}

package il.ac.tau.cs.software1.polynomial;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Part A (Questions 1 - 6).
 * These are the examples from the assignment document, and not much more: passing them does
 * not guarantee a full grade. You are welcome to add tests of your own.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class PolynomialTest {

    // Numbers of type double are compared up to a tiny difference
    private static final double EPSILON = 1e-9;

    // Checks that the coefficients of p are exactly the given ones, starting from x^0
    private static void assertCoefficients(Polynomial p, double... expected) {
        assertNotNull(p, "the method returned null instead of a polynomial");
        for (int n = 0; n < expected.length; n++) {
            assertEquals(expected[n], p.getCoefficient(n), EPSILON, "the coefficient of x^" + n);
        }
        assertEquals(0.0, p.getCoefficient(expected.length), EPSILON,
                "the coefficient of x^" + expected.length);
    }

    // ------------------------------------------------------------ Question 1

    @Test
    void q1_coefficientsAndDegree() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0}); // 1 + 2x + 3x^2

        assertEquals(2, p.getDegree());
        assertCoefficients(p, 1.0, 2.0, 3.0);
        assertEquals(0.0, p.getCoefficient(7), EPSILON);

        Polynomial zero = new Polynomial();
        assertEquals(0, zero.getDegree());
        assertEquals(0.0, zero.getCoefficient(0), EPSILON);
    }

    @Test
    void q1_degreeIgnoresZeroCoefficients() {
        // 4 + 5x + 0x^2 + 0x^3 is a polynomial of degree 1
        assertEquals(1, new Polynomial(new double[]{4.0, 5.0, 0.0, 0.0}).getDegree());
        // A constant is a polynomial of degree 0
        assertEquals(0, new Polynomial(new double[]{7.0}).getDegree());
    }

    @Test
    void q1_constructorKeepsItsOwnCopyOfTheArray() {
        double[] coefficients = {1.0, 2.0, 3.0};
        Polynomial p = new Polynomial(coefficients);

        coefficients[1] = 100.0;

        assertEquals(2.0, p.getCoefficient(1), EPSILON);
    }

    /*  custom test methods */
    @Test
void q3_addsCompleteCancellationYieldsZeroPolynomial() {
    Polynomial p = new Polynomial(new double[]{1.0, -2.0, 3.0});
    Polynomial negP = new Polynomial(new double[]{-1.0, 2.0, -3.0});

    Polynomial sum = p.adds(negP);
    assertEquals(0, sum.getDegree());
    assertCoefficients(sum, 0.0);
}

@Test
void q3_addsMultipleTopTermsCancelOut() {
    // (5 + 2x + 3x^2 + 4x^3) + (-3x^2 - 4x^3) = 5 + 2x (degree drops from 3 to 1)
    Polynomial p1 = new Polynomial(new double[]{5.0, 2.0, 3.0, 4.0});
    Polynomial p2 = new Polynomial(new double[]{0.0, 0.0, -3.0, -4.0});

    Polynomial sum = p1.adds(p2);
    assertEquals(1, sum.getDegree());
    assertCoefficients(sum, 5.0, 2.0);
}

@Test
void q3_addsWithZeroPolynomial() {
    Polynomial p = new Polynomial(new double[]{2.0, 0.0, 4.0});
    Polynomial zero = new Polynomial();

    assertCoefficients(p.adds(zero), 2.0, 0.0, 4.0);
    assertEquals(2, p.adds(zero).getDegree());

    assertCoefficients(zero.adds(p), 2.0, 0.0, 4.0);
    assertEquals(2, zero.adds(p).getDegree());
}

@Test
void q3_multiplyNegativeAndZeroEdgeCases() {
    Polynomial p = new Polynomial(new double[]{2.0, -3.0, 4.0});
    Polynomial zero = new Polynomial();

    // Negative scalar
    Polynomial neg = p.multiply(-1.5);
    assertCoefficients(neg, -3.0, 4.5, -6.0);
    assertEquals(2, neg.getDegree());

    // Multiplying zero polynomial by a non-zero scalar stays zero polynomial
    Polynomial stillZero = zero.multiply(5.0);
    assertCoefficients(stillZero, 0.0);
    assertEquals(0, stillZero.getDegree());
}
    @Test
    void q1_defaultConstructorCreatesZeroPolynomial() {
        Polynomial p1 = new Polynomial();
        assertEquals(0, p1.getDegree());
        assertEquals(0.0, p1.getCoefficient(0));
        assertEquals(0.0, p1.getCoefficient(5));
    }

    @Test
    void q1_arrayConstructorAndGetters() {
        // p2 = 1 + 2x + 3x^2
        Polynomial p2 = new Polynomial(new double[]{1.0, 2.0, 3.0});
        assertEquals(2, p2.getDegree());
        assertEquals(1.0, p2.getCoefficient(0));
        assertEquals(2.0, p2.getCoefficient(1));
        assertEquals(3.0, p2.getCoefficient(2));
        // Beyond degree must return 0.0
        assertEquals(0.0, p2.getCoefficient(3));
        assertEquals(0.0, p2.getCoefficient(7));
    }

    @Test
    void q1_trailingZerosIgnoredInDegree() {
        // 4 + 5x + 0x^2 + 0x^3 -> degree should be 1
        Polynomial p = new Polynomial(new double[]{4.0, 5.0, 0.0, 0.0});
        assertEquals(1, p.getDegree());
        assertEquals(4.0, p.getCoefficient(0));
        assertEquals(5.0, p.getCoefficient(1));
        assertEquals(0.0, p.getCoefficient(2));
        assertEquals(0.0, p.getCoefficient(3));
    }

    @Test
    void q1_constantAndZeroArrayPolynomials() {
        // Non-zero constant (single cell)
        Polynomial c1 = new Polynomial(new double[]{5.0});
        assertEquals(0, c1.getDegree());
        assertEquals(5.0, c1.getCoefficient(0));
        assertEquals(0.0, c1.getCoefficient(1));

        // Non-zero constant with trailing zeros
        Polynomial c2 = new Polynomial(new double[]{5.0, 0.0, 0.0});
        assertEquals(0, c2.getDegree());
        assertEquals(5.0, c2.getCoefficient(0));
        assertEquals(0.0, c2.getCoefficient(2));

        // Zero polynomial from array of zeros
        Polynomial zeroArr = new Polynomial(new double[]{0.0, 0.0, 0.0});
        assertEquals(0, zeroArr.getDegree());
        assertEquals(0.0, zeroArr.getCoefficient(0));
        assertEquals(0.0, zeroArr.getCoefficient(1));
    }

    @Test
    void q1_negativeAndZeroInternalCoefficients() {
        // -2 + 0x - 4.5x^2 + 0x^3 -> degree 2
        Polynomial p = new Polynomial(new double[]{-2.0, 0.0, -4.5, 0.0});
        assertEquals(2, p.getDegree());
        assertEquals(-2.0, p.getCoefficient(0));
        assertEquals(0.0, p.getCoefficient(1));
        assertEquals(-4.5, p.getCoefficient(2));
        assertEquals(0.0, p.getCoefficient(3));
    }
    @Test
void q2_setZeroBeyondDegreeDoesNotChangePolynomial() {
    Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});

    p.setCoefficient(10, 0.0); // n > degree and c == 0
    assertCoefficients(p, 1.0, 2.0, 3.0);
    assertEquals(2, p.getDegree());
    assertEquals(0.0, p.getCoefficient(10));
}

@Test
void q2_setLeadingCoefficientToZeroSkipsInternalZeros() {
    // 4 + 0x + 0x^2 + 5x^3 -> setting x^3 to 0 should drop degree straight to 0
    Polynomial p = new Polynomial(new double[]{4.0, 0.0, 0.0, 5.0});
    assertEquals(3, p.getDegree());

    p.setCoefficient(3, 0.0);
    assertCoefficients(p, 4.0);
    assertEquals(0, p.getDegree());
    assertEquals(0.0, p.getCoefficient(3));
}

@Test
void q2_setAllCoefficientsToZeroYieldsZeroPolynomial() {
    Polynomial p = new Polynomial(new double[]{1.0, 2.0});

    p.setCoefficient(1, 0.0); // becomes constant 1.0
    assertEquals(0, p.getDegree());
    assertCoefficients(p, 1.0);

    p.setCoefficient(0, 0.0); // becomes zero polynomial 0.0
    assertEquals(0, p.getDegree());
    assertCoefficients(p, 0.0);
}

@Test
void q2_setCoefficientOnZeroPolynomial() {
    Polynomial p = new Polynomial();

    // Setting index 0 to a non-zero constant keeps degree 0
    p.setCoefficient(0, 7.5);
    assertEquals(0, p.getDegree());
    assertCoefficients(p, 7.5);

    // Setting a higher power grows the polynomial
    p.setCoefficient(3, -2.0);
    assertEquals(3, p.getDegree());
    assertCoefficients(p, 7.5, 0.0, 0.0, -2.0);
}
@Test
void q4_computeConstantAndZeroPolynomials() {
    Polynomial constant = new Polynomial(new double[]{7.5});
    assertEquals(7.5, constant.computePolynomial(0.0), EPSILON);
    assertEquals(7.5, constant.computePolynomial(42.0), EPSILON);
    assertEquals(7.5, constant.computePolynomial(-10.5), EPSILON);

    Polynomial zero = new Polynomial();
    assertEquals(0.0, zero.computePolynomial(0.0), EPSILON);
    assertEquals(0.0, zero.computePolynomial(-5.0), EPSILON);
}

@Test
void q4_computeHigherDegreeAndRootEvaluation() {
    // p(x) = -6 + 11x - 6x^2 + x^3 = (x - 1)(x - 2)(x - 3)
    Polynomial p = new Polynomial(new double[]{-6.0, 11.0, -6.0, 1.0});

    // Roots evaluate to 0
    assertEquals(0.0, p.computePolynomial(1.0), EPSILON);
    assertEquals(0.0, p.computePolynomial(2.0), EPSILON);
    assertEquals(0.0, p.computePolynomial(3.0), EPSILON);

    // Negative x with odd powers: (-2 - 1)(-2 - 2)(-2 - 3) = (-3)(-4)(-5) = -60.0
    assertEquals(-60.0, p.computePolynomial(-2.0), EPSILON);
}

@Test
void q4_computeWithInternalZeroCoefficients() {
    // p(x) = 2 + 0x + 0x^2 - 4x^3 + 0x^4 + x^5
    Polynomial sparse = new Polynomial(new double[]{2.0, 0.0, 0.0, -4.0, 0.0, 1.0});

    // At x = 2.0: 2 - 4(8) + 32 = 2.0
    assertEquals(2.0, sparse.computePolynomial(2.0), EPSILON);
    // At x = -2.0: 2 - 4(-8) + (-32) = 2.0
    assertEquals(2.0, sparse.computePolynomial(-2.0), EPSILON);
}

    // ------------------------------------------------------------ Question 2

    @Test
    void q2_setCoefficient() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});

        p.setCoefficient(1, 5.0); // 1 + 5x + 3x^2

        assertCoefficients(p, 1.0, 5.0, 3.0);
        assertEquals(2, p.getDegree());
    }

    @Test
    void q2_setCoefficientBeyondTheDegree() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});

        p.setCoefficient(5, 2.5); // 1 + 2x + 3x^2 + 2.5x^5
        assertCoefficients(p, 1.0, 2.0, 3.0, 0.0, 0.0, 2.5);
        assertEquals(5, p.getDegree());

        p.setCoefficient(5, 0.0); // 1 + 2x + 3x^2 again
        assertEquals(2, p.getDegree());
    }

    // ------------------------------------------------------------ Question 3

    @Test
    void q3_multiply() {
        Polynomial p2 = new Polynomial(new double[]{1.0, 2.0, 3.0});

        Polynomial p3 = p2.multiply(2.0); // 2 + 4x + 6x^2

        assertCoefficients(p3, 2.0, 4.0, 6.0);
        assertCoefficients(p2, 1.0, 2.0, 3.0); // p2 itself is not changed
        assertEquals(0, p2.multiply(0.0).getDegree()); // the zero polynomial
    }

    @Test
    void q3_adds() {
        Polynomial p2 = new Polynomial(new double[]{1.0, 2.0, 3.0});
        Polynomial p3 = new Polynomial(new double[]{2.0, 4.0, 6.0});

        Polynomial p4 = p2.adds(p3); // 3 + 6x + 9x^2

        assertCoefficients(p4, 3.0, 6.0, 9.0);
        assertEquals(2, p4.getDegree());
        assertCoefficients(p2, 1.0, 2.0, 3.0); // p2 and p3 are not changed
        assertCoefficients(p3, 2.0, 4.0, 6.0);
    }

    @Test
    void q3_addsPolynomialsOfDifferentDegrees() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0});

        // (1 + 2x + 3x^2) + (1 + x) = 2 + 3x + 3x^2
        assertCoefficients(p.adds(new Polynomial(new double[]{1.0, 1.0})), 2.0, 3.0, 3.0);
        assertCoefficients(new Polynomial(new double[]{1.0, 1.0}).adds(p), 2.0, 3.0, 3.0);

        // The highest powers may cancel out: (1 + 2x + 3x^2) + (-3x^2) = 1 + 2x
        assertEquals(1, p.adds(new Polynomial(new double[]{0.0, 0.0, -3.0})).getDegree());
    }

    // ------------------------------------------------------------ Question 4

    @Test
    void q4_computePolynomial() {
        Polynomial p = new Polynomial(new double[]{1.0, 2.0, 3.0}); // 1 + 2x + 3x^2

        assertEquals(34.0, p.computePolynomial(3.0), EPSILON);
        assertEquals(1.0, p.computePolynomial(0.0), EPSILON);
        assertEquals(2.0, p.computePolynomial(-1.0), EPSILON);
        assertEquals(2.75, p.computePolynomial(0.5), EPSILON);
        assertEquals(0.0, new Polynomial().computePolynomial(3.0), EPSILON);
    }

    // ------------------------------------------------------------ Question 5

    @Test
    void q5_getFirstDerivation() {
        Polynomial p4 = new Polynomial(new double[]{3.0, 6.0, 9.0}); // 3 + 6x + 9x^2

        Polynomial p5 = p4.getFirstDerivation(); // 6 + 18x

        assertCoefficients(p5, 6.0, 18.0);
        assertEquals(1, p5.getDegree());
        assertCoefficients(p4, 3.0, 6.0, 9.0); // p4 itself is not changed
    }

    @Test
    void q5_derivativeOfAConstantIsTheZeroPolynomial() {
        Polynomial derivative = new Polynomial(new double[]{7.0}).getFirstDerivation();

        assertEquals(0, derivative.getDegree());
        assertEquals(0.0, derivative.getCoefficient(0), EPSILON);
    }
    /*  custom */
    @Test
void q5_derivativeOfZeroPolynomial() {
    Polynomial zero = new Polynomial();
    Polynomial deriv = zero.getFirstDerivation();

    assertEquals(0, deriv.getDegree());
    assertCoefficients(deriv, 0.0);
}

@Test
void q5_higherDegreeAndRepeatedDerivatives() {
    // p(x) = 4 - 3x + 0x^2 + 2x^3 - 5x^4
    Polynomial p = new Polynomial(new double[]{4.0, -3.0, 0.0, 2.0, -5.0});

    // p'(x) = -3 + 0x + 6x^2 - 20x^3
    Polynomial first = p.getFirstDerivation();
    assertEquals(3, first.getDegree());
    assertCoefficients(first, -3.0, 0.0, 6.0, -20.0);

    // p''(x) = 0 + 12x - 60x^2
    Polynomial second = first.getFirstDerivation();
    assertEquals(2, second.getDegree());
    assertCoefficients(second, 0.0, 12.0, -60.0);

    // p'''(x) = 12 - 120x
    Polynomial third = second.getFirstDerivation();
    assertEquals(1, third.getDegree());
    assertCoefficients(third, 12.0, -120.0);

    // p^(4)(x) = -120 (constant)
    Polynomial fourth = third.getFirstDerivation();
    assertEquals(0, fourth.getDegree());
    assertCoefficients(fourth, -120.0);

    // p^(5)(x) = 0 (zero polynomial)
    Polynomial fifth = fourth.getFirstDerivation();
    assertEquals(0, fifth.getDegree());
    assertCoefficients(fifth, 0.0);
}

@Test
void q5_derivativeOfLinearPolynomialIsConstant() {
    // 10 - 4.5x -> -4.5
    Polynomial linear = new Polynomial(new double[]{10.0, -4.5});
    Polynomial deriv = linear.getFirstDerivation();

    assertEquals(0, deriv.getDegree());
    assertCoefficients(deriv, -4.5);
}
@Test
void q6_localMaximumAndInflectionPoint() {
    // Local maximum: p(x) = -x^2 + 4x - 1 -> p'(x) = -2x + 4, p''(x) = -2
    Polynomial maxParabola = new Polynomial(new double[]{-1.0, 4.0, -1.0});
    assertTrue(maxParabola.isExtrema(2.0));
    assertFalse(maxParabola.isExtrema(0.0));

    // Inflection point: p(x) = x^3 -> p'(0) = 0, p''(0) = 0 (not an extremum)
    Polynomial cubic = new Polynomial(new double[]{0.0, 0.0, 0.0, 1.0});
    assertFalse(cubic.isExtrema(0.0));
    assertFalse(cubic.isExtrema(1.0));
}

@Test
void q6_constantAndZeroPolynomialsHaveNoExtrema() {
    Polynomial constant = new Polynomial(new double[]{5.0});
    assertFalse(constant.isExtrema(0.0));
    assertFalse(constant.isExtrema(3.0));

    Polynomial zero = new Polynomial();
    assertFalse(zero.isExtrema(0.0));
}
    // ------------------------------------------------------------ Question 6

    @Test
    void q6_isExtrema() {
        // x^2 - 2x has a minimum at x = 1: its first derivative is 2x - 2, and its second is 2
        Polynomial parabola = new Polynomial(new double[]{0.0, -2.0, 1.0});
        assertTrue(parabola.isExtrema(1.0));
        assertFalse(parabola.isExtrema(0.0));

        // x^3: both derivatives are 0 at x = 0, so according to our test it is not an extremum
        Polynomial cubic = new Polynomial(new double[]{0.0, 0.0, 0.0, 1.0});
        assertFalse(cubic.isExtrema(0.0));
    }
}

package com.korshunova.triangle.service;

import com.korshunova.triangle.model.TriangleType;

import java.util.Arrays;

/**
 * Checks whether three side lengths form a triangle and determines its type.
 * All arithmetic is done in {@code long}: for sides up to Integer.MAX_VALUE the sum of two
 * squares is below 2^63, so no overflow is possible.
 */
public final class TriangleClassifier {

    private TriangleClassifier() {
    }

    /**
     * @return true if all sides are positive and every side is strictly less than the sum of the other two
     *         (degenerate "flat" triangles with a + b = c are not triangles)
     */
    public static boolean isTriangle(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }
        long x = a;
        long y = b;
        long z = c;
        return x + y > z && x + z > y && y + z > x;
    }

    /**
     * Determines the triangle type by comparing the square of the longest side
     * with the sum of squares of the other two (law of cosines).
     *
     * @throws IllegalArgumentException if the sides do not form a triangle
     */
    public static TriangleType classify(int a, int b, int c) {
        if (!isTriangle(a, b, c)) {
            throw new IllegalArgumentException(
                    "Sides " + a + ", " + b + ", " + c + " do not form a triangle.");
        }
        long[] s = {a, b, c};
        Arrays.sort(s);
        long legs = s[0] * s[0] + s[1] * s[1];
        long hypotenuse = s[2] * s[2];
        if (legs == hypotenuse) {
            return TriangleType.RIGHT;
        }
        return legs > hypotenuse ? TriangleType.ACUTE : TriangleType.OBTUSE;
    }
}

package com.korshunova.triangle.data;

import com.korshunova.triangle.model.TriangleType;

import org.testng.annotations.DataProvider;

import java.util.ArrayList;
import java.util.List;

/**
 * Test data for triangle existence and type tests (DT-11..DT-27).
 * Values come from DOMAIN_TESTING.csv.
 */
public final class TriangleClassifierTestData {

    private TriangleClassifierTestData() {
    }

    @DataProvider(name = "triangles")
    public static Object[][] triangles() {
        return new Object[][]{
                {1, 1, 1},                                  // DT-11
                {5, 5, 5},
                {2, 2, 3},                                  // DT-12
                {3, 4, 5},
                {4, 5, 6},
                {2, 3, 4},                                  // DT-13 x + y - z = 1
                {1, 2147483647, 2147483647},
                {2147483647, 2147483647, 2147483647}        // DT-16 overflow check
        };
    }

    @DataProvider(name = "degenerate")
    public static Object[][] degenerate() {
        return permutations(new int[]{1, 1, 2}, new int[]{1, 2, 3}, new int[]{2, 3, 5});
    }

    @DataProvider(name = "tooLongSide")
    public static Object[][] tooLongSide() {
        return permutations(new int[]{1, 2, 4}, new int[]{1, 1, 3}, new int[]{1, 1, 100});
    }

    @DataProvider(name = "otherNonTriangles")
    public static Object[][] otherNonTriangles() {
        return new Object[][]{
                {1, 1, 2147483647},                         // DT-17
                {1073741823, 1073741824, 2147483647},
                {0, 1, 1},                                  // DT-18
                {1, 0, 1},
                {1, 1, 0},
                {-1, 2, 2},
                {-2147483648, -2147483648, -2147483648}
        };
    }

    @DataProvider(name = "types")
    public static Object[][] types() {
        return new Object[][]{
                // DT-19, DT-20: right
                {3, 4, 5, TriangleType.RIGHT},
                {5, 12, 13, TriangleType.RIGHT},
                {6, 8, 10, TriangleType.RIGHT},
                {8, 15, 17, TriangleType.RIGHT},
                {20, 21, 29, TriangleType.RIGHT},
                {5, 3, 4, TriangleType.RIGHT},
                {4, 5, 3, TriangleType.RIGHT},
                {13, 12, 5, TriangleType.RIGHT},
                // DT-21..DT-23: acute
                {1, 1, 1, TriangleType.ACUTE},
                {2147483647, 2147483647, 2147483647, TriangleType.ACUTE},
                {4, 5, 6, TriangleType.ACUTE},
                {4, 4, 5, TriangleType.ACUTE},
                {2, 2, 2, TriangleType.ACUTE},
                {6, 7, 8, TriangleType.ACUTE},
                {5, 5, 7, TriangleType.ACUTE},
                {4, 7, 8, TriangleType.ACUTE},
                {8, 7, 4, TriangleType.ACUTE},
                // DT-24..DT-26: obtuse
                {2, 3, 4, TriangleType.OBTUSE},
                {3, 4, 6, TriangleType.OBTUSE},
                {7, 8, 14, TriangleType.OBTUSE},
                {14, 8, 7, TriangleType.OBTUSE},
                {2, 2, 3, TriangleType.OBTUSE},
                {4, 8, 9, TriangleType.OBTUSE},
                {9, 4, 8, TriangleType.OBTUSE},
                {1073741823, 1073741824, 2147483646, TriangleType.OBTUSE}
        };
    }

    @DataProvider(name = "rightTrianglePermutations")
    public static Object[][] rightTrianglePermutations() {
        return permutations(new int[]{3, 4, 5});
    }

    @DataProvider(name = "notTriangles")
    public static Object[][] notTriangles() {
        return new Object[][]{
                {1, 2, 3},
                {1, 1, 5},
                {0, 4, 5},
                {-3, 4, 5}
        };
    }

    /** All 6 orderings of every given triple, so the "long" side is tried in every position. */
    private static Object[][] permutations(int[]... triples) {
        List<Object[]> rows = new ArrayList<>();
        for (int[] t : triples) {
            int x = t[0], y = t[1], z = t[2];
            rows.add(new Object[]{x, y, z});
            rows.add(new Object[]{x, z, y});
            rows.add(new Object[]{y, x, z});
            rows.add(new Object[]{y, z, x});
            rows.add(new Object[]{z, x, y});
            rows.add(new Object[]{z, y, x});
        }
        return rows.toArray(new Object[0][]);
    }
}

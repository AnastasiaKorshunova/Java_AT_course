package com.korshunova.triangle.data;

import org.testng.annotations.DataProvider;

/**
 * Test data for console dialogue tests (DT-28..DT-31, DT-34).
 * Values come from DOMAIN_TESTING.csv.
 */
public final class TriangleAppTestData {

    private TriangleAppTestData() {
    }

    @DataProvider(name = "dialogues")
    public static Object[][] dialogues() {
        return new Object[][]{
                {"3", "4", "5", "right-angled"},                   // DT-28
                {"4", "5", "6", "acute-angled"},                   // DT-29
                {"2", "3", "4", "obtuse-angled"},                  // DT-30
                {"1", "2", "3", "NOT the sides of a triangle"}     // DT-31
        };
    }

    @DataProvider(name = "sideLines")
    public static Object[][] sideLines() {
        return new Object[][]{
                {"7", 7},
                {" 12 ", 12},
                {"2147483647", 2147483647}
        };
    }

    @DataProvider(name = "verdicts")
    public static Object[][] verdicts() {
        return new Object[][]{
                {3, 4, 5, "These numbers are the sides of a triangle. Type: right-angled triangle."},
                {1, 1, 1, "These numbers are the sides of a triangle. Type: acute-angled triangle."},
                {2, 2, 3, "These numbers are the sides of a triangle. Type: obtuse-angled triangle."},
                {1, 1, 2, "These numbers are NOT the sides of a triangle."}
        };
    }
}

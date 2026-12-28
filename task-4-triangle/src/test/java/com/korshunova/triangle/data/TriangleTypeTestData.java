package com.korshunova.triangle.data;

import com.korshunova.triangle.model.TriangleType;

import org.testng.annotations.DataProvider;

/**
 * Test data for triangle type names.
 */
public final class TriangleTypeTestData {

    private TriangleTypeTestData() {
    }

    @DataProvider(name = "displayNames")
    public static Object[][] displayNames() {
        return new Object[][]{
                {TriangleType.RIGHT, "right-angled"},
                {TriangleType.ACUTE, "acute-angled"},
                {TriangleType.OBTUSE, "obtuse-angled"}
        };
    }
}

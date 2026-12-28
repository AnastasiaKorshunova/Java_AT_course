package com.korshunova.triangle.service;

import com.korshunova.triangle.data.TriangleClassifierTestData;
import com.korshunova.triangle.model.TriangleType;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TriangleClassifierTest {

    // ---------- isTriangle ----------

    @Test(dataProvider = "triangles", dataProviderClass = TriangleClassifierTestData.class,
            description = "DT-11..DT-13, DT-16: x + y > z is a triangle")
    public void validTriangles(int a, int b, int c) {
        assertTrue(TriangleClassifier.isTriangle(a, b, c));
    }

    @Test(dataProvider = "degenerate", dataProviderClass = TriangleClassifierTestData.class,
            description = "DT-14: x + y = z (all permutations) is not a triangle")
    public void degenerateIsNotTriangle(int a, int b, int c) {
        assertFalse(TriangleClassifier.isTriangle(a, b, c));
    }

    @Test(dataProvider = "tooLongSide", dataProviderClass = TriangleClassifierTestData.class,
            description = "DT-15: x + y < z (all permutations) is not a triangle")
    public void tooLongSideIsNotTriangle(int a, int b, int c) {
        assertFalse(TriangleClassifier.isTriangle(a, b, c));
    }

    @Test(dataProvider = "otherNonTriangles", dataProviderClass = TriangleClassifierTestData.class,
            description = "DT-17, DT-18: large non-triangles and non-positive sides")
    public void otherNonTriangles(int a, int b, int c) {
        assertFalse(TriangleClassifier.isTriangle(a, b, c));
    }

    // ---------- classify ----------

    @Test(dataProvider = "types", dataProviderClass = TriangleClassifierTestData.class,
            description = "DT-19..DT-26: triangle type")
    public void classifiesTriangle(int a, int b, int c, TriangleType expected) {
        assertEquals(TriangleClassifier.classify(a, b, c), expected);
    }

    @Test(dataProvider = "rightTrianglePermutations", dataProviderClass = TriangleClassifierTestData.class,
            description = "DT-20: result does not depend on side order")
    public void orderDoesNotMatter(int a, int b, int c) {
        assertEquals(TriangleClassifier.classify(a, b, c), TriangleType.RIGHT);
    }

    @Test(dataProvider = "notTriangles", dataProviderClass = TriangleClassifierTestData.class,
            expectedExceptions = IllegalArgumentException.class,
            description = "DT-27: non-triangle is rejected with IllegalArgumentException")
    public void rejectsNonTriangle(int a, int b, int c) {
        TriangleClassifier.classify(a, b, c);
    }
}

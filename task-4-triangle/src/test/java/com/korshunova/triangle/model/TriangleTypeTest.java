package com.korshunova.triangle.model;

import com.korshunova.triangle.data.TriangleTypeTestData;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TriangleTypeTest {

    @Test(dataProvider = "displayNames", dataProviderClass = TriangleTypeTestData.class,
            description = "getDisplayName returns a readable name")
    public void displayName(TriangleType type, String expected) {
        assertEquals(type.getDisplayName(), expected);
    }

    @Test(description = "exactly three triangle types exist")
    public void values() {
        assertEquals(TriangleType.values(),
                new TriangleType[]{TriangleType.RIGHT, TriangleType.ACUTE, TriangleType.OBTUSE});
    }
}

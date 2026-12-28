package com.korshunova.triangle.data;

import org.testng.annotations.DataProvider;

/**
 * Test data for side input tests (DT-01..DT-10).
 * Values come from DOMAIN_TESTING.csv.
 */
public final class InputValidatorTestData {

    private InputValidatorTestData() {
    }

    @DataProvider(name = "validSides")
    public static Object[][] validSides() {
        return new Object[][]{
                {"1", 1},                    // DT-01 lower bound
                {"2", 2},                    // DT-02
                {"5", 5},
                {"100", 100},
                {"2147483647", 2147483647},  // DT-03 upper bound
                {"  7  ", 7},                // DT-04 spaces are trimmed
                {"+5", 5},
                {"007", 7}
        };
    }

    @DataProvider(name = "invalidSides")
    public static Object[][] invalidSides() {
        return new Object[][]{
                // DT-05 zero
                {"0", "not a positive number"},
                {"-0", "not a positive number"},
                {"+0", "not a positive number"},
                // DT-06 negative
                {"-1", "not a positive number"},
                {"-100", "not a positive number"},
                {"-2147483648", "not a positive number"},
                {"-2147483649", "not a positive number"},
                // DT-07 above int range
                {"2147483648", "too large"},
                {"99999999999999999999", "too large"},
                // DT-08 fractional / exponent
                {"3.5", "not an integer"},
                {"3,5", "not an integer"},
                {"1e3", "not an integer"},
                {"5.0", "not an integer"},
                // DT-09 non-numeric text
                {"abc", "not an integer"},
                {"five", "not an integer"},
                {"12a", "not an integer"},
                {"0x1F", "not an integer"},
                {"1 2", "not an integer"},
                {"--5", "not an integer"},
                {"+", "not an integer"},
                {"-", "not an integer"},
                // DT-10 null / empty / blank
                {null, "must not be empty"},
                {"", "must not be empty"},
                {"   ", "must not be empty"},
                {"\t", "must not be empty"},
                {"\n", "must not be empty"}
        };
    }
}

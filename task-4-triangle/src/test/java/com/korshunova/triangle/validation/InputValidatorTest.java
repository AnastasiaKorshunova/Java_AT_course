package com.korshunova.triangle.validation;

import com.korshunova.triangle.data.InputValidatorTestData;
import com.korshunova.triangle.exception.InvalidInputException;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.expectThrows;
import static org.testng.Assert.assertTrue;

public class InputValidatorTest {

    @Test(dataProvider = "validSides", dataProviderClass = InputValidatorTestData.class,
            description = "DT-01..DT-04: valid natural numbers are accepted")
    public void acceptsPositiveIntegers(String raw, int expected) throws InvalidInputException {
        assertEquals(InputValidator.parseSide(raw), expected);
    }

    @Test(dataProvider = "invalidSides", dataProviderClass = InputValidatorTestData.class,
            description = "DT-05..DT-10: invalid input is rejected with a clear message")
    public void rejectsInvalidInput(String raw, String expectedMessagePart) {
        InvalidInputException e = expectThrows(InvalidInputException.class, () -> InputValidator.parseSide(raw));
        assertTrue(e.getMessage().contains(expectedMessagePart), e.getMessage());
    }
}

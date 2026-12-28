package com.korshunova.triangle.app;

import com.korshunova.triangle.data.TriangleAppTestData;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

public class TriangleAppTest {

    private ByteArrayOutputStream buffer;
    private PrintStream out;
    private InputStream originalIn;
    private PrintStream originalOut;

    /** Pre-condition: every test (and every data-provider row) starts with a clean output buffer. */
    @BeforeMethod
    public void setUp() {
        buffer = new ByteArrayOutputStream();
        out = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        originalIn = System.in;
        originalOut = System.out;
    }

    /** Post-condition: restore the real console streams in case a test replaced them. */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
        out.close();
    }

    private static Scanner input(String... lines) {
        return new Scanner(new ByteArrayInputStream(
                (String.join("\n", lines) + "\n").getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
    }

    private String output() {
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test(dataProvider = "dialogues", dataProviderClass = TriangleAppTestData.class,
            description = "DT-28..DT-31: run prints the verdict for three sides")
    public void runPrintsVerdict(String a, String b, String c, String expectedFragment) {
        String verdict = TriangleApp.run(input(a, b, c), out);
        assertTrue(verdict.contains(expectedFragment), verdict);
        assertTrue(output().contains(verdict));
    }

    @Test(description = "DT-32: invalid values are reported and asked again")
    public void runRepromptsOnInvalidInput() {
        String verdict = TriangleApp.run(input("abc", "0", "3", "-4", "4", "5"), out);
        assertTrue(verdict.contains("right-angled"), verdict);
        String printed = output();
        assertTrue(printed.contains("'abc' is not an integer number."), printed);
        assertTrue(printed.contains("'0' is not a positive number."), printed);
        assertTrue(printed.contains("'-4' is not a positive number."), printed);
    }

    @Test(description = "DT-33: input that ends early is handled")
    public void runHandlesEndOfInput() {
        assertEquals(TriangleApp.run(input("3", "4"), out), TriangleApp.INPUT_ENDED);
    }

    @Test(dataProvider = "sideLines", dataProviderClass = TriangleAppTestData.class,
            description = "DT-34: readSide returns the first valid value")
    public void readSideReturnsValue(String line, int expected) {
        assertEquals(TriangleApp.readSide(input(line), out, "a"), Integer.valueOf(expected));
        assertTrue(output().startsWith("a = "));
    }

    @Test(description = "DT-35: readSide returns null on empty input stream")
    public void readSideReturnsNullAtEnd() {
        assertNull(TriangleApp.readSide(new Scanner(InputStream.nullInputStream()), out, "b"));
    }

    @Test(dataProvider = "verdicts", dataProviderClass = TriangleAppTestData.class,
            description = "describe builds the verdict text")
    public void describe(int a, int b, int c, String expected) {
        assertEquals(TriangleApp.describe(a, b, c), expected);
    }

    @Test(description = "DT-36: main reads from System.in and writes to System.out")
    public void mainUsesStandardStreams() {
        System.setIn(new ByteArrayInputStream("6\n8\n10\n".getBytes(StandardCharsets.UTF_8)));
        System.setOut(out);
        TriangleApp.main(new String[0]);
        assertTrue(output().contains("right-angled"), output());
    }
}

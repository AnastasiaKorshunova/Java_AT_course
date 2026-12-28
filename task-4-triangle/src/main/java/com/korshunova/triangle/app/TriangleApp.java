package com.korshunova.triangle.app;

import com.korshunova.triangle.exception.InvalidInputException;
import com.korshunova.triangle.model.TriangleType;
import com.korshunova.triangle.service.TriangleClassifier;
import com.korshunova.triangle.validation.InputValidator;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * Console entry point: reads three sides a, b, c and prints whether they form a triangle and of which type.
 * An invalid value is reported and the same side is asked again.
 */
public final class TriangleApp {

    static final String NOT_A_TRIANGLE = "These numbers are NOT the sides of a triangle.";
    static final String INPUT_ENDED = "Input ended before three numbers were entered.";

    private TriangleApp() {
    }

    public static void main(String[] args) {
        run(new Scanner(System.in), System.out);
    }

    /**
     * Runs one dialogue with the user.
     *
     * @return the printed verdict (also written to {@code out})
     */
    public static String run(Scanner in, PrintStream out) {
        out.println("Enter three positive integers - the sides of a triangle.");
        int[] sides = new int[3];
        String[] names = {"a", "b", "c"};
        for (int i = 0; i < sides.length; i++) {
            Integer side = readSide(in, out, names[i]);
            if (side == null) {
                out.println(INPUT_ENDED);
                return INPUT_ENDED;
            }
            sides[i] = side;
        }
        String verdict = describe(sides[0], sides[1], sides[2]);
        out.println(verdict);
        return verdict;
    }

    /**
     * Prompts until a valid side is typed.
     *
     * @return the side, or {@code null} if input ended
     */
    static Integer readSide(Scanner in, PrintStream out, String name) {
        while (true) {
            out.print(name + " = ");
            if (!in.hasNextLine()) {
                out.println();
                return null;
            }
            String line = in.nextLine();
            try {
                return InputValidator.parseSide(line);
            } catch (InvalidInputException e) {
                out.println("Invalid input: " + e.getMessage() + " Please enter a positive integer.");
            }
        }
    }

    /**
     * @return human-readable verdict for the given sides
     */
    static String describe(int a, int b, int c) {
        if (!TriangleClassifier.isTriangle(a, b, c)) {
            return NOT_A_TRIANGLE;
        }
        TriangleType type = TriangleClassifier.classify(a, b, c);
        return "These numbers are the sides of a triangle. Type: " + type.getDisplayName() + " triangle.";
    }
}

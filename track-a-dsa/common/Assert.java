package common;

import java.util.Arrays;
import java.util.Objects;

public final class Assert {
    private Assert() {}

    public static void check(boolean actual, boolean expected, String label) {
        if (actual != expected) {
            throw new AssertionError(label + " | expected: " + expected + ", got: " + actual);
        }
        System.out.println("[PASS] " + label);
    }

    public static void check(int actual, int expected, String label) {
        if (actual != expected) {
            throw new AssertionError(label + " | expected: " + expected + ", got: " + actual);
        }
        System.out.println("[PASS] " + label);
    }

    public static void check(Object actual, Object expected, String label) {
        if (!Objects.equals(actual, expected)) {
            throw new AssertionError(label + " | expected: " + expected + ", got: " + actual);
        }
        System.out.println("[PASS] " + label);
    }

    public static void checkArray(int[] actual, int[] expected, String label) {
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    label + " | expected: " + Arrays.toString(expected) + ", got: " + Arrays.toString(actual));
        }
        System.out.println("[PASS] " + label);
    }
}

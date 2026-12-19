public class CalculatorTest {

    private static final double EPSILON = 1e-9;
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        runTest("testAddPositiveNumbers", () ->
                assertEquals(7.0, calculator.add(3, 4)));
        runTest("testAddNegativeNumbers", () ->
                assertEquals(-1.0, calculator.add(-3, 2)));
        runTest("testAddDecimals", () ->
                assertEquals(5.5, calculator.add(2.2, 3.3)));

        runTest("testSubtractPositiveNumbers", () ->
                assertEquals(6.0, calculator.subtract(10, 4)));
        runTest("testSubtractResultNegative", () ->
                assertEquals(-2.0, calculator.subtract(3, 5)));

        runTest("testMultiplyPositiveNumbers", () ->
                assertEquals(15.0, calculator.multiply(3, 5)));
        runTest("testMultiplyByZero", () ->
                assertEquals(0.0, calculator.multiply(7, 0)));
        runTest("testMultiplyNegativeNumbers", () ->
                assertEquals(12.0, calculator.multiply(-3, -4)));

        runTest("testDivideExact", () ->
                assertEquals(3.0, calculator.divide(12, 4)));
        runTest("testDivideDecimals", () ->
                assertEquals(2.5, calculator.divide(5, 2)));
        runTest("testDivideByZeroThrows", () ->
                assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0)));

        System.out.println();
        System.out.println("Results: " + passed + " passed, " + failed + " failed");

        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void runTest(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("PASS: " + name);
        } catch (AssertionError | Exception e) {
            failed++;
            System.out.println("FAIL: " + name + " -> " + e.getMessage());
        }
    }

    private static void assertEquals(double expected, double actual) {
        if (Math.abs(expected - actual) > EPSILON) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, Runnable action) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) {
                return;
            }
            throw new AssertionError(
                    "Expected " + expectedType.getSimpleName() + " but got " + t.getClass().getSimpleName());
        }
        throw new AssertionError("Expected " + expectedType.getSimpleName() + " to be thrown, but nothing was thrown");
    }
}

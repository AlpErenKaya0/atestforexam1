import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import atestforexam1.Calculator;

class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    void testOperations() {
        assertAll("Calculator operations",
            () -> assertEquals(10, calculator.add(7, 3), "Addition is wrong"),
            () -> assertEquals(5, calculator.subtract(10, 5), "Subtraction is wrong"),
            () -> assertEquals(20, calculator.multiply(4, 5), "Multiplication is wrong"),
            () -> assertEquals(2.5, calculator.divide(5, 2), "Division is wrong")
        );
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }
}
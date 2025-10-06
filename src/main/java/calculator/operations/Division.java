package calculator.operations;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Performs division using BigDecimal with scale and rounding.
 */
public class Division implements Operation {

    private static final int SCALE = 10;

    @Override
    public BigDecimal calculate(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a.divide(b, SCALE, RoundingMode.HALF_UP);
    }
}

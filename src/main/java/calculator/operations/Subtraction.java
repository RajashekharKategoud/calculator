package calculator.operations;

import java.math.BigDecimal;

/**
 * Performs subtraction using BigDecimal.
 */
public class Subtraction implements Operation {

    @Override
    public BigDecimal calculate(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }
}

package calculator.operations;

import java.math.BigDecimal;

/**
 * Performs multiplication using BigDecimal.
 */
public class Multiplication implements Operation {

    @Override
    public BigDecimal calculate(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }
}

package calculator.operations;

import java.math.BigDecimal;

/**
 * Performs addition using BigDecimal for precision.
 */
public class Addition implements Operation {

    @Override
    public BigDecimal calculate(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }
}

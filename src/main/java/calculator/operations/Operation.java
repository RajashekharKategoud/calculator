package calculator.operations;

import java.math.BigDecimal;

/**
 * Defines contract for all calculator operations.
 */
public interface Operation {
    BigDecimal calculate(BigDecimal a, BigDecimal b);
}

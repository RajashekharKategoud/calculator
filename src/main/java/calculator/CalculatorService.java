package calculator;

import calculator.factory.OperationFactory;
import calculator.factory.OperationType;
import calculator.operations.Operation;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Calculator service that uses OperationFactory to perform calculations.
 */
public class CalculatorService {

    private final OperationFactory operationFactory;

    public CalculatorService(OperationFactory operationFactory) {
        this.operationFactory = operationFactory;
    }

    public BigDecimal calculate(BigDecimal a, BigDecimal b, OperationType type) {
        Optional<Operation> operation = operationFactory.getOperation(type);
        return operation
                .map(op -> op.calculate(a, b))
                .orElseThrow(() -> new IllegalArgumentException("Invalid operation type"));
    }
}

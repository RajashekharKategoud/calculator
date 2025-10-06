package calculator.factory;

import calculator.operations.*;

import java.util.Optional;

/**
 * Factory class for creating Operation instances based on OperationType.
 */
public class OperationFactory {

    public Optional<Operation> getOperation(OperationType type) {
        if (type == null) {
            return Optional.empty();
        }

        return switch (type) {
            case ADD -> Optional.of(new Addition());
            case SUBTRACT -> Optional.of(new Subtraction());
            case MULTIPLY -> Optional.of(new Multiplication());
            case DIVIDE -> Optional.of(new Division());
        };
    }
}

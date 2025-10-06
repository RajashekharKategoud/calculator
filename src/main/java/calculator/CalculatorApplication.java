package calculator;

import calculator.factory.OperationFactory;
import calculator.factory.OperationType;

import java.math.BigDecimal;

public class CalculatorApplication {

    public static void main(String[] args) {
        CalculatorService calculator = new CalculatorService(new OperationFactory());

        BigDecimal num1 = new BigDecimal("10.5");
        BigDecimal num2 = new BigDecimal("2.5");

        System.out.println("Addition: " + calculator.calculate(num1, num2, OperationType.ADD));
        System.out.println("Subtraction: " + calculator.calculate(num1, num2, OperationType.SUBTRACT));
        System.out.println("Multiplication: " + calculator.calculate(num1, num2, OperationType.MULTIPLY));
        System.out.println("Division: " + calculator.calculate(num1, num2, OperationType.DIVIDE));
    }
}

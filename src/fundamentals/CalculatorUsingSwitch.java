package fundamentals;

/**
 * Exercise 5: CalculatorUsingSwitch
 *
 * Problem:
 *   Take two numbers and an operator (like "+", "-", "*", "/") and print the
 *   result of applying that operator to the two numbers.
 *
 * Approach:
 *   Store the two numbers and the operator in variables.
 *   Use a switch statement on the operator String to pick the right calculation.
 *   The default case handles an unknown operator, and division also checks for
 *   division by zero before dividing.
 *
 * Sample input / output:
 *   Input:  firstNumber = 12.0, secondNumber = 4.0, operator = "/"
 *   Output: 12.0 / 4.0 = 3.0
 */
public class CalculatorUsingSwitch {

    public static void main(String[] args) {
        // Hardcoded sample input.
        // (In a real program you could read these with a Scanner.)
        double firstNumber = 12.0;
        double secondNumber = 4.0;
        String operator = "/";

        // We use this flag so we only print a result line when the operation was valid.
        boolean validOperation = true;
        double result = 0.0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                // Guard against division by zero before we divide.
                if (secondNumber == 0) {
                    System.out.println("Error: cannot divide by zero.");
                    validOperation = false;
                } else {
                    result = firstNumber / secondNumber;
                }
                break;
            default:
                // Any operator we did not plan for ends up here.
                System.out.println("Error: unknown operator '" + operator + "'.");
                validOperation = false;
                break;
        }

        // Only print the calculation if nothing went wrong above.
        if (validOperation) {
            System.out.println(firstNumber + " " + operator + " " + secondNumber + " = " + result);
        }
    }
}

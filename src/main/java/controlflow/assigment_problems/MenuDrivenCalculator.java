package controlflow.assigment_problems;

public class MenuDrivenCalculator {

    public void calculate(double a, double b, char operator) {
        switch (operator) {
            case '+':
                System.out.println("Result: " + (a + b));
                break;
            case '-':
                System.out.println("Result: " + (a - b));
                break;
            case '*':
                System.out.println("Result: " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println("Result: " + (a / b));
                }
                break;
            default:
                System.out.println("Invalid operator");
                break;
        }
    }

    public static void main(String[] args) {
        MenuDrivenCalculator calc = new MenuDrivenCalculator();

        // Test cases
        calc.calculate(10, 4, '+'); // Expected: Result: 14.0
        calc.calculate(10, 0, '/'); // Expected: Cannot divide by zero
        calc.calculate(10, 4, '%'); // Expected: Invalid operator
    }
}

package controlflow.assigment_problems;

public class PositiveNegativeZero {

    public void classifyNumber(int number) {
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    }

    public static void main(String[] args) {
        PositiveNegativeZero pnz = new PositiveNegativeZero();

        // Test cases
        pnz.classifyNumber(15); // Expected: Positive
        pnz.classifyNumber(-4); // Expected: Negative
        pnz.classifyNumber(0);  // Expected: Zero
    }
}

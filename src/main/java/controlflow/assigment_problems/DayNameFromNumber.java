package controlflow.assigment_problems;

public class DayNameFromNumber {

    public void printDayName(int dayNumber) {
        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day number");
                break;
        }
    }

    public static void main(String[] args) {
        DayNameFromNumber dn = new DayNameFromNumber();

        // Test cases
        dn.printDayName(3);  // Expected: Wednesday
        dn.printDayName(9);  // Expected: Invalid day number
    }
}

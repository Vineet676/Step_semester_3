package controlflow.assigment_problems;

public class LoginAttemptSimulator {

    public void simulateLogin(String correctCode, String[] attempts) {
        for (int i = 0; i < attempts.length && i < 3; i++) {
            if (attempts[i].equals(correctCode)) {
                System.out.println("Access granted on attempt " + (i + 1));
                break;
            }
            // If this was the last allowed attempt and none matched, print denied
            if (i == attempts.length - 1 || i == 2) {
                // We need to check whether any previous attempt matched; if not, deny
                boolean anyMatched = false;
                for (int j = 0; j < attempts.length && j < 3; j++) {
                    if (attempts[j].equals(correctCode)) {
                        anyMatched = true;
                        break;
                    }
                }
                if (!anyMatched) {
                    System.out.println("Access denied — all attempts used");
                }
            }
        }
    }

    public static void main(String[] args) {
        LoginAttemptSimulator sim = new LoginAttemptSimulator();

        // Test case 1
        String correctCode1 = "1234";
        String[] attempts1 = {"0000", "1234", "9999"};
        sim.simulateLogin(correctCode1, attempts1); // Expected: Access granted on attempt 2

        // Test case 2
        String correctCode2 = "1234";
        String[] attempts2 = {"1111", "2222", "3333"};
        sim.simulateLogin(correctCode2, attempts2); // Expected: Access denied — all attempts used
    }
}

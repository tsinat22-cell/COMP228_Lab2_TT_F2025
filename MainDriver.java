import java.math.BigDecimal;
import java.util.Scanner;

public class MainDriver {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalCases = 5;

        for (int i = 1; i <= totalCases; i++) {
            System.out.println("\n--- Interest Calculation Case #" + i + " ---");
            boolean validInput = false;

            while (!validInput) {
                try {
                    System.out.print("Enter Principal (e.g., 1500.00): ");
                    String principalStr = scanner.nextLine();

                    System.out.print("Enter Annual Rate (e.g., 4.75): ");
                    String rateStr = scanner.nextLine();

                    System.out.print("Enter Time in years (e.g., 5.0): ");
                    String timeStr = scanner.nextLine();

                    // Create Interest object (validates input automatically)
                    Interest interestObj = new Interest(principalStr, rateStr, timeStr);
                    validInput = true;

                    // Calculate Simple Interest (BigDecimal)
                    BigDecimal si = interestObj.calculateSimpleInterest(
                            new BigDecimal(principalStr),
                            new BigDecimal(rateStr),
                            new BigDecimal(timeStr));
                    System.out.println("Simple Interest: $" + si.toPlainString());

                    // Calculate Compound Interest (Double overload)
                    BigDecimal ci = interestObj.calculateCompoundInterest(
                            Double.parseDouble(principalStr),
                            Double.parseDouble(rateStr),
                            Double.parseDouble(timeStr));
                    System.out.println("Compound Interest: $" + ci.toPlainString());

                    System.out.println("------------------------------");

                } catch (IllegalArgumentException e) {
                    System.err.println("Input Error: " + e.getMessage());
                    System.out.println("Please re-enter your values.");
                } catch (Exception e) {
                    System.err.println("Unexpected error: " + e.getMessage());
                    System.out.println("Try again.");
                }
            }
        }

        scanner.close();
        System.out.println("\nProgram finished. All 5 cases processed.");
    }
}

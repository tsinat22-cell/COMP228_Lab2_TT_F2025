import java.math.BigDecimal;
import java.math.RoundingMode;

public class Interest {

    private BigDecimal principal;
    private BigDecimal rate; // annual interest rate in percent
    private BigDecimal time; // in years

    // Constructor with basic validation
    public Interest(String principalStr, String rateStr, String timeStr) {

        // Convert and validate inputs
        this.principal = validateDecimal(principalStr, "Principal");
        this.rate = validateDecimal(rateStr, "Rate");
        this.time = validateDecimal(timeStr, "Time");

        // Extra check: must include decimal
        if (!principalStr.contains(".")) {
            throw new IllegalArgumentException("Principal must be a decimal number (e.g., 1500.00)");
        }
        if (!rateStr.contains(".")) {
            throw new IllegalArgumentException("Rate must be a decimal number (e.g., 4.75)");
        }
    }

    // Validate input: numeric, non-negative
    private BigDecimal validateDecimal(String valueStr, String fieldName) {
        BigDecimal value;
        try {
            value = new BigDecimal(valueStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a number.");
        }

        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(fieldName + " cannot be negative.");
        }

        return value;
    }

    // ------------------- Simple Interest -------------------
    public BigDecimal calculateSimpleInterest(BigDecimal p, BigDecimal r, BigDecimal t) {
        return p.multiply(r).multiply(t).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    // Overloaded method using double
    public BigDecimal calculateSimpleInterest(double p, double r, double t) {
        return calculateSimpleInterest(new BigDecimal(p), new BigDecimal(r), new BigDecimal(t));
    }

    // ------------------- Compound Interest -------------------
    public BigDecimal calculateCompoundInterest(BigDecimal p, BigDecimal r, BigDecimal t) {
        // Convert rate to decimal
        BigDecimal rateDecimal = r.divide(new BigDecimal("100"), 10, RoundingMode.HALF_UP);
        BigDecimal base = BigDecimal.ONE.add(rateDecimal);

        // CI formula: P * ((1 + R/100)^T - 1)
        double powResult = Math.pow(base.doubleValue(), t.doubleValue());
        BigDecimal amount = p.multiply(new BigDecimal(powResult));
        return amount.subtract(p).setScale(2, RoundingMode.HALF_UP);
    }

    // Overloaded method using double
    public BigDecimal calculateCompoundInterest(double p, double r, double t) {
        return calculateCompoundInterest(new BigDecimal(p), new BigDecimal(r), new BigDecimal(t));
    }
}

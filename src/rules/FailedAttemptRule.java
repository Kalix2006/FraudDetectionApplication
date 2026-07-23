package rules;

import model.RuleResult;
import model.Transaction;
import model.Customer;

/**
 * Fraud rule that checks for multiple failed attempts before a successful transaction.
 * Pattern of failed attempts often indicates brute force attacks.
 */
public class FailedAttemptRule extends FraudRule {

    private int maxFailedAttempts;

    public FailedAttemptRule(int maxFailedAttempts) {
        super("Failed Attempt Rule", 15, "Multiple failed attempts detected");
        this.maxFailedAttempts = maxFailedAttempts;
    }

    @Override
    public RuleResult evaluate(Transaction transaction, Customer customer) {
        if (customer == null) {
            return createResult(false, "No customer data available");
        }

        int failedAttempts = customer.getFailedAttempts();
        boolean triggered = failedAttempts >= maxFailedAttempts;

        String message = triggered
            ? String.format("Customer has %d failed attempts (threshold: %d)",
                failedAttempts, maxFailedAttempts)
            : "Failed attempts within acceptable range";

        return createResult(triggered, message);
    }

    @Override
    public int getRiskScore() {
        return baseRiskScore;
    }

    public int getMaxFailedAttempts() {
        return maxFailedAttempts;
    }

    public void setMaxFailedAttempts(int maxFailedAttempts) {
        this.maxFailedAttempts = maxFailedAttempts;
    }
}
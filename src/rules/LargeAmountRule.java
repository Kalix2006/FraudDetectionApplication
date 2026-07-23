package rules;

import model.RuleResult;
import model.Transaction;
import model.Customer;

/**
 * Fraud rule that checks if transaction amount exceeds configured threshold.
 * Large transactions often indicate fraud attempts.
 */
public class LargeAmountRule extends FraudRule {

    private double threshold;

    public LargeAmountRule(double threshold) {
        super("Large Amount Rule", 30, "Transaction amount exceeds configured threshold");
        this.threshold = threshold;
    }

    @Override
    public RuleResult evaluate(Transaction transaction, Customer customer) {
        boolean triggered = transaction.getAmount() > threshold;
        String message = triggered
            ? String.format("Amount $%.2f exceeds threshold $%.2f", transaction.getAmount(), threshold)
            : "Amount within acceptable range";

        return createResult(triggered, message);
    }

    @Override
    public int getRiskScore() {
        return baseRiskScore;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }
}
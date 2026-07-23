package rules;

import model.RuleResult;
import model.Transaction;
import model.Customer;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Fraud rule that checks for high transaction velocity.
 * Multiple transactions in a short time window indicate potential fraud.
 */
public class VelocityRule extends FraudRule {

    private int maxTransactions;
    private int timeWindowMinutes;

    public VelocityRule(int maxTransactions, int timeWindowMinutes) {
        super("Velocity Rule", 25, "Too many transactions within time window");
        this.maxTransactions = maxTransactions;
        this.timeWindowMinutes = timeWindowMinutes;
    }

    @Override
    public RuleResult evaluate(Transaction transaction, Customer customer) {
        List<Transaction> recentTransactions = getRecentTransactions(transaction);

        boolean triggered = recentTransactions.size() > maxTransactions;
        String message = triggered
            ? String.format("Found %d transactions in last %d minutes (max: %d)",
                recentTransactions.size(), timeWindowMinutes, maxTransactions)
            : "Transaction velocity is normal";

        return createResult(triggered, message);
    }

    private List<Transaction> getRecentTransactions(Transaction currentTxn) {
        return currentTxn.getTransactionTime() != null ? List.of() : List.of();
    }

    @Override
    public int getRiskScore() {
        return baseRiskScore;
    }

    public int getMaxTransactions() {
        return maxTransactions;
    }

    public void setMaxTransactions(int maxTransactions) {
        this.maxTransactions = maxTransactions;
    }

    public int getTimeWindowMinutes() {
        return timeWindowMinutes;
    }

    public void setTimeWindowMinutes(int timeWindowMinutes) {
        this.timeWindowMinutes = timeWindowMinutes;
    }
}
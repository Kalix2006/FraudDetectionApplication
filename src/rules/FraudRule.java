package rules;

import model.RuleResult;
import model.Transaction;
import model.Customer;

/**
 * Abstract base class for all fraud detection rules.
 * Each rule evaluates a specific aspect of a transaction for fraud indicators.
 * This demonstrates abstraction - defining a common contract for all rules.
 */
public abstract class FraudRule {

    protected String ruleName;
    protected int baseRiskScore;
    protected String description;

    public FraudRule(String ruleName, int baseRiskScore, String description) {
        this.ruleName = ruleName;
        this.baseRiskScore = baseRiskScore;
        this.description = description;
    }

    /**
     * Evaluates the transaction against this rule's logic.
     * This is the core method that each concrete rule implements.
     * @param transaction The transaction to evaluate
     * @param customer The customer associated with the transaction
     * @return The result of the rule evaluation
     */
    public abstract RuleResult evaluate(Transaction transaction, Customer customer);

    /**
     * Gets the risk score contributed by this rule when triggered.
     * @return The base risk score for this rule
     */
    public abstract int getRiskScore();

    /**
     * Gets the name of this rule for identification.
     * @return The rule name
     */
    public String getRuleName() {
        return ruleName;
    }

    /**
     * Gets the description of this rule.
     * @return The rule description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Creates a standard RuleResult for this rule.
     * @param triggered Whether the rule was triggered
     * @param message Additional message about the evaluation
     * @return The RuleResult object
     */
    protected RuleResult createResult(boolean triggered, String message) {
        return new RuleResult(
                ruleName,
                triggered,
                triggered ? getRiskScore() : 0,
                message
        );
    }

    @Override
    public String toString() {
        return String.format("FraudRule: %s (Risk: %d)", ruleName, baseRiskScore);
    }
}
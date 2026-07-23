package rules;

import model.RuleResult;
import model.Transaction;
import model.Customer;

/**
 * Fraud rule that checks if transaction originates from an unfamiliar location.
 * Transactions from unknown locations may indicate account compromise.
 */
public class ForeignLocationRule extends FraudRule {

    public ForeignLocationRule() {
        super("Foreign Location Rule", 35, "Transaction from unknown location");
    }

    @Override
    public RuleResult evaluate(Transaction transaction, Customer customer) {
        if (customer == null) {
            return createResult(false, "No customer data available");
        }

        String transactionLocation = transaction.getLocation();
        boolean isKnownLocation = customer.isKnownLocation(transactionLocation);

        boolean triggered = !isKnownLocation;
        String message = triggered
            ? String.format("Location '%s' is not in customer's known locations", transactionLocation)
            : "Location is recognized";

        return createResult(triggered, message);
    }

    @Override
    public int getRiskScore() {
        return baseRiskScore;
    }
}
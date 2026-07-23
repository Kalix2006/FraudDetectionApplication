package rules;

import model.RuleResult;
import model.Transaction;
import model.Customer;
import java.util.HashSet;
import java.util.Set;

/**
 * Fraud rule that checks if merchant is on a blacklist.
 * High-risk merchants are flagged for investigation.
 */
public class MerchantRiskRule extends FraudRule {

    private Set<String> merchantBlacklist;

    public MerchantRiskRule() {
        super("Merchant Risk Rule", 40, "Transaction with blacklisted merchant");
        this.merchantBlacklist = new HashSet<>();
        initializeDefaultBlacklist();
    }

    private void initializeDefaultBlacklist() {
        merchantBlacklist.add("MERC-001");
        merchantBlacklist.add("MERC-002");
        merchantBlacklist.add("SUSP-999");
    }

    @Override
    public RuleResult evaluate(Transaction transaction, Customer customer) {
        String merchantId = transaction.getMerchantId();
        boolean isBlacklisted = merchantBlacklist.contains(merchantId);

        boolean triggered = isBlacklisted;
        String message = triggered
            ? String.format("Merchant '%s' is on the blacklist", merchantId)
            : "Merchant is not flagged";

        return createResult(triggered, message);
    }

    @Override
    public int getRiskScore() {
        return baseRiskScore;
    }

    public void addToBlacklist(String merchantId) {
        merchantBlacklist.add(merchantId);
    }

    public void removeFromBlacklist(String merchantId) {
        merchantBlacklist.remove(merchantId);
    }

    public boolean isBlacklisted(String merchantId) {
        return merchantBlacklist.contains(merchantId);
    }
}
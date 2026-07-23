package engine;

import model.Customer;
import model.RuleResult;
import model.Transaction;
import rules.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Engine for evaluating fraud rules against transactions.
 * Uses runtime polymorphism to evaluate different rule types through a common interface.
 */
public class RuleEngine {

    private List<FraudRule> rules;

    public RuleEngine() {
        this.rules = new ArrayList<>();
    }

    public void addRule(FraudRule rule) {
        rules.add(rule);
    }

    public void removeRule(FraudRule rule) {
        rules.remove(rule);
    }

    public List<RuleResult> evaluateAllRules(Transaction transaction, Customer customer) {
        List<RuleResult> results = new ArrayList<>();

        for (FraudRule rule : rules) {
            RuleResult result = rule.evaluate(transaction, customer);
            results.add(result);
        }

        return results;
    }

    public List<RuleResult> evaluateRules(Transaction transaction, Customer customer) {
        return evaluateAllRules(transaction, customer);
    }

    public List<RuleResult> evaluateRules() {
        return new ArrayList<>();
    }

    public List<FraudRule> getRules() {
        return new ArrayList<>(rules);
    }

    public void clearRules() {
        rules.clear();
    }

    public int getRuleCount() {
        return rules.size();
    }

    public FraudRule findRuleByName(String ruleName) {
        return rules.stream()
                .filter(r -> r.getRuleName().equals(ruleName))
                .findFirst()
                .orElse(null);
    }
}
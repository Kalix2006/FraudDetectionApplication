package engine;

import model.Alert;
import model.Customer;
import model.RuleResult;
import model.Transaction;
import service.AlertService;
import java.util.List;

/**
 * Decision engine that orchestrates fraud analysis.
 * Combines rule evaluation, risk calculation, and alert generation.
 */
public class DecisionEngine {

    private RuleEngine ruleEngine;
    private RiskCalculator riskCalculator;
    private AlertService alertService;

    public DecisionEngine(RuleEngine ruleEngine, RiskCalculator riskCalculator, AlertService alertService) {
        this.ruleEngine = ruleEngine;
        this.riskCalculator = riskCalculator;
        this.alertService = alertService;
    }

    public Transaction analyzeTransaction(Transaction transaction, Customer customer) {
        List<RuleResult> results = ruleEngine.evaluateRules(transaction, customer);

        int totalScore = riskCalculator.calculateTotalRiskScore(results);
        String status = riskCalculator.determineRiskStatus(totalScore);

        transaction.setRiskScore(totalScore);
        transaction.setStatus(status);
        transaction.setAnalyzed(true);

        if (riskCalculator.isHighRisk(totalScore)) {
            generateAlert(transaction, customer, results, "HIGH", totalScore);
        } else if (riskCalculator.isSuspicious(totalScore)) {
            generateAlert(transaction, customer, results, "MEDIUM", totalScore);
        }

        return transaction;
    }

    private void generateAlert(Transaction transaction, Customer customer,
                               List<RuleResult> results, String severity, int score) {
        int triggeredCount = riskCalculator.getTriggeredRuleCount(results);

        StringBuilder messageBuilder = new StringBuilder();
        messageBuilder.append(String.format("Risk Score: %d, Triggered Rules: %d. ",
                score, triggeredCount));

        for (RuleResult result : results) {
            if (result.isTriggered()) {
                messageBuilder.append(result.getRuleName()).append(" ");
            }
        }

        alertService.createAlert(
                transaction.getTransactionId(),
                transaction.getCustomerId(),
                "FRAUD_ALERT",
                severity,
                messageBuilder.toString(),
                score
        );
    }

    public RuleEngine getRuleEngine() {
        return ruleEngine;
    }

    public void setRuleEngine(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    public RiskCalculator getRiskCalculator() {
        return riskCalculator;
    }

    public void setRiskCalculator(RiskCalculator riskCalculator) {
        this.riskCalculator = riskCalculator;
    }

    public AlertService getAlertService() {
        return alertService;
    }

    public void setAlertService(AlertService alertService) {
        this.alertService = alertService;
    }
}
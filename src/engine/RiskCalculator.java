package engine;

import model.RuleResult;
import java.util.List;

/**
 * Calculator for computing total risk score from multiple rule results.
 * Aggregates individual rule scores to produce a comprehensive risk assessment.
 */
public class RiskCalculator {

    private int highRiskThreshold;
    private int warningThreshold;

    public RiskCalculator() {
        this.highRiskThreshold = 60;
        this.warningThreshold = 30;
    }

    public RiskCalculator(int highRiskThreshold, int warningThreshold) {
        this.highRiskThreshold = highRiskThreshold;
        this.warningThreshold = warningThreshold;
    }

    public int calculateTotalRiskScore(List<RuleResult> results) {
        int totalScore = 0;

        for (RuleResult result : results) {
            if (result.isTriggered()) {
                totalScore += result.getRiskScore();
            }
        }

        return totalScore;
    }

    public String determineRiskStatus(int totalScore) {
        if (totalScore >= highRiskThreshold) {
            return "FRAUDULENT";
        } else if (totalScore >= warningThreshold) {
            return "SUSPICIOUS";
        } else {
            return "SAFE";
        }
    }

    public String getRiskStatusWithExplanation(int totalScore) {
        if (totalScore >= highRiskThreshold) {
            return "FRAUDULENT (Score: " + totalScore + " >= " + highRiskThreshold + ")";
        } else if (totalScore >= warningThreshold) {
            return "SUSPICIOUS (Score: " + totalScore + " >= " + warningThreshold + ")";
        } else {
            return "SAFE (Score: " + totalScore + " < " + warningThreshold + ")";
        }
    }

    public boolean isHighRisk(int totalScore) {
        return totalScore >= highRiskThreshold;
    }

    public boolean isSuspicious(int totalScore) {
        return totalScore >= warningThreshold && totalScore < highRiskThreshold;
    }

    public boolean isSafe(int totalScore) {
        return totalScore < warningThreshold;
    }

    public int getHighRiskThreshold() {
        return highRiskThreshold;
    }

    public void setHighRiskThreshold(int highRiskThreshold) {
        this.highRiskThreshold = highRiskThreshold;
    }

    public int getWarningThreshold() {
        return warningThreshold;
    }

    public void setWarningThreshold(int warningThreshold) {
        this.warningThreshold = warningThreshold;
    }

    public int getTriggeredRuleCount(List<RuleResult> results) {
        return (int) results.stream()
                .filter(RuleResult::isTriggered)
                .count();
    }
}
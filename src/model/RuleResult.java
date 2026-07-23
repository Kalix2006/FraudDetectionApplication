package model;

/**
 * Represents the result of a fraud rule evaluation.
 * Contains information about which rule was triggered and the associated risk score.
 */
public class RuleResult {
    private String ruleName;
    private boolean triggered;
    private int riskScore;
    private String description;

    public RuleResult() {
    }

    public RuleResult(String ruleName, boolean triggered, int riskScore, String description) {
        this.ruleName = ruleName;
        this.triggered = triggered;
        this.riskScore = riskScore;
        this.description = description;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public boolean isTriggered() {
        return triggered;
    }

    public void setTriggered(boolean triggered) {
        this.triggered = triggered;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("RuleResult: %s - Triggered: %s, Risk Score: %d - %s",
                ruleName, triggered, riskScore, description);
    }
}
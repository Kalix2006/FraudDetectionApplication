package service;

import model.FraudReport;
import model.RuleResult;
import model.Transaction;
import util.FileUtil;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service layer for Report operations.
 * Implements Reportable interface for report generation.
 */
public class ReportService implements interfaces.Reportable {

    private List<Transaction> transactions;
    private List<RuleResult> ruleResults;

    public ReportService() {
        this.transactions = new ArrayList<>();
        this.ruleResults = new ArrayList<>();
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public void setRuleResults(List<RuleResult> ruleResults) {
        this.ruleResults = ruleResults;
    }

    @Override
    public FraudReport generateReport() {
        return generateReport(LocalDate.now());
    }

    @Override
    public FraudReport generateReport(LocalDate date) {
        FraudReport report = new FraudReport(date);

        List<Transaction> dateTransactions = transactions.stream()
                .filter(t -> t.getTransactionTime().toLocalDate().equals(date))
                .toList();

        report.setTotalTransactions(dateTransactions.size());

        int safe = 0, suspicious = 0, fraudulent = 0;
        Map<String, Integer> ruleCounts = new HashMap<>();
        List<Transaction> highRisk = new ArrayList<>();

        for (Transaction txn : dateTransactions) {
            String status = txn.getStatus();
            if ("SAFE".equalsIgnoreCase(status)) {
                safe++;
            } else if ("SUSPICIOUS".equalsIgnoreCase(status)) {
                suspicious++;
            } else if ("FRAUDULENT".equalsIgnoreCase(status)) {
                fraudulent++;
            }

            if (txn.getRiskScore() >= 60) {
                highRisk.add(txn);
            }
        }

        for (RuleResult result : ruleResults) {
            if (result.isTriggered()) {
                String ruleName = result.getRuleName();
                ruleCounts.put(ruleName, ruleCounts.getOrDefault(ruleName, 0) + 1);
            }
        }

        report.setSafeTransactions(safe);
        report.setSuspiciousTransactions(suspicious);
        report.setFraudulentTransactions(fraudulent);
        report.setRuleTriggerCounts(ruleCounts);
        report.setHighRiskTransactions(highRisk);
        report.calculateFraudPercentage();

        return report;
    }

    @Override
    public FraudReport generateHighRiskReport(int threshold) {
        FraudReport report = new FraudReport();
        report.setTotalTransactions(transactions.size());

        List<Transaction> highRisk = transactions.stream()
                .filter(t -> t.getRiskScore() >= threshold)
                .toList();

        report.setHighRiskTransactions(highRisk);
        return report;
    }

    @Override
    public boolean exportReport(FraudReport report, String filePath) {
        try {
            StringBuilder content = new StringBuilder();
            content.append(report.generateSummary());
            content.append(report.generateRuleStatistics());
            content.append(report.generateHighRiskReport(60));

            FileUtil.writeLines(filePath, List.of(content.toString().split("\n")));
            return true;
        } catch (Exception e) {
            System.err.println("Error exporting report: " + e.getMessage());
            return false;
        }
    }
}
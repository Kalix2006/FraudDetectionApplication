package service;

import model.Alert;
import util.FileUtil;
import java.util.ArrayList;
import java.util.List;

/**
 * Service layer for Alert operations.
 * Implements Alertable interface for alert management.
 */
public class AlertService implements interfaces.Alertable {

    private List<Alert> alerts;
    private String alertsFilePath;

    public AlertService(String alertsFilePath) {
        this.alertsFilePath = alertsFilePath;
        this.alerts = new ArrayList<>();
        loadAlerts();
    }

    private void loadAlerts() {
        alerts.clear();
        FileUtil.createFileIfNotExists(alertsFilePath);

        List<String> lines = FileUtil.readLines(alertsFilePath);
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                Alert alert = parseAlert(line);
                if (alert != null) {
                    alerts.add(alert);
                }
            }
        }
    }

    private Alert parseAlert(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length >= 7) {
                Alert alert = new Alert();
                alert.setAlertId(parts[0].trim());
                alert.setAlertType(parts[1].trim());
                alert.setSeverity(parts[2].trim());
                alert.setTransactionId(parts[3].trim());
                alert.setCustomerId(parts[4].trim());
                alert.setRiskScore(Integer.parseInt(parts[5].trim()));
                alert.setMessage(parts[6].trim());
                return alert;
            }
        } catch (Exception e) {
            System.err.println("Error parsing alert: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Alert createAlert(Alert alert) {
        alerts.add(alert);
        saveAlert(alert);
        return alert;
    }

    private void saveAlert(Alert alert) {
        FileUtil.appendLine(alertsFilePath, alert.toLogFormat());
    }

    public Alert createAlert(String transactionId, String customerId, String alertType,
                            String severity, String message, int riskScore) {
        Alert alert = new Alert(transactionId, customerId, alertType, severity, message, riskScore);
        return createAlert(alert);
    }

    @Override
    public List<Alert> getAllAlerts() {
        return new ArrayList<>(alerts);
    }

    @Override
    public List<Alert> getAlertsBySeverity(String severity) {
        return alerts.stream()
                .filter(a -> a.getSeverity().equalsIgnoreCase(severity))
                .toList();
    }

    @Override
    public List<Alert> getAlertsByTransaction(String transactionId) {
        return alerts.stream()
                .filter(a -> a.getTransactionId().equals(transactionId))
                .toList();
    }

    @Override
    public void clearAlerts() {
        alerts.clear();
        FileUtil.clearFile(alertsFilePath);
    }

    public int getAlertCount() {
        return alerts.size();
    }
}
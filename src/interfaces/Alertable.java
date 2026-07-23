package interfaces;

import model.Alert;

/**
 * Interface for classes that can generate alerts.
 * Implemented by services that need to create and manage fraud alerts.
 */
public interface Alertable {

    /**
     * Creates and returns a new alert.
     * @param alert The alert to create
     * @return The created alert
     */
    Alert createAlert(Alert alert);

    /**
     * Gets all alerts in the system.
     * @return List of all alerts
     */
    java.util.List<Alert> getAllAlerts();

    /**
     * Gets alerts filtered by severity level.
     * @param severity The severity level to filter by
     * @return List of alerts matching the severity
     */
    java.util.List<Alert> getAlertsBySeverity(String severity);

    /**
     * Gets alerts for a specific transaction.
     * @param transactionId The transaction ID to search for
     * @return List of alerts for the transaction
     */
    java.util.List<Alert> getAlertsByTransaction(String transactionId);

    /**
     * Clears all alerts from the system.
     */
    void clearAlerts();
}
package model;

import java.time.LocalDateTime;

/**
 * Represents a financial transaction in the system.
 * This is a core domain model that stores all transaction details.
 */
public class Transaction {
    private String transactionId;
    private String customerId;
    private String merchantId;
    private double amount;
    private String location;
    private String deviceId;
    private LocalDateTime transactionTime;
    private String status;
    private boolean analyzed;
    private int riskScore;

    public Transaction() {
    }

    public Transaction(String transactionId, String customerId, String merchantId,
                       double amount, String location, String deviceId,
                       LocalDateTime transactionTime) {
        this.transactionId = transactionId;
        this.customerId = customerId;
        this.merchantId = merchantId;
        this.amount = amount;
        this.location = location;
        this.deviceId = deviceId;
        this.transactionTime = transactionTime;
        this.status = "PENDING";
        this.analyzed = false;
        this.riskScore = 0;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public LocalDateTime getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(LocalDateTime transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAnalyzed() {
        return analyzed;
    }

    public void setAnalyzed(boolean analyzed) {
        this.analyzed = analyzed;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    @Override
    public String toString() {
        return String.format("Transaction[%s] Customer: %s, Amount: $%.2f, Location: %s, Status: %s, Risk: %d",
                transactionId, customerId, amount, location, status, riskScore);
    }

    public String toCSV() {
        return String.format("%s,%s,%s,%.2f,%s,%s,%s,%s",
                transactionId, customerId, merchantId, amount, location,
                deviceId, transactionTime.toString(), status);
    }

    public static Transaction fromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 8) {
            return null;
        }
        Transaction txn = new Transaction();
        txn.setTransactionId(parts[0]);
        txn.setCustomerId(parts[1]);
        txn.setMerchantId(parts[2]);
        txn.setAmount(Double.parseDouble(parts[3]));
        txn.setLocation(parts[4]);
        txn.setDeviceId(parts[5]);
        txn.setTransactionTime(LocalDateTime.parse(parts[6]));
        txn.setStatus(parts[7]);
        return txn;
    }
}
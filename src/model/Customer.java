package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the fraud detection system.
 * Contains customer profile information including known locations and devices.
 */
public class Customer {
    private String customerId;
    private String customerName;
    private String homeLocation;
    private List<String> knownDevices;
    private double averageTransactionAmount;
    private int failedAttempts;
    private List<String> knownLocations;

    public Customer() {
        this.knownDevices = new ArrayList<>();
        this.knownLocations = new ArrayList<>();
        this.failedAttempts = 0;
    }

    public Customer(String customerId, String customerName, String homeLocation) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.homeLocation = homeLocation;
        this.knownDevices = new ArrayList<>();
        this.knownLocations = new ArrayList<>();
        this.knownLocations.add(homeLocation);
        this.failedAttempts = 0;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getHomeLocation() {
        return homeLocation;
    }

    public void setHomeLocation(String homeLocation) {
        this.homeLocation = homeLocation;
    }

    public List<String> getKnownDevices() {
        return knownDevices;
    }

    public void setKnownDevices(List<String> knownDevices) {
        this.knownDevices = knownDevices;
    }

    public void addKnownDevice(String deviceId) {
        if (!this.knownDevices.contains(deviceId)) {
            this.knownDevices.add(deviceId);
        }
    }

    public boolean isKnownDevice(String deviceId) {
        return this.knownDevices.contains(deviceId);
    }

    public double getAverageTransactionAmount() {
        return averageTransactionAmount;
    }

    public void setAverageTransactionAmount(double averageTransactionAmount) {
        this.averageTransactionAmount = averageTransactionAmount;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public void incrementFailedAttempts() {
        this.failedAttempts++;
    }

    public void resetFailedAttempts() {
        this.failedAttempts = 0;
    }

    public List<String> getKnownLocations() {
        return knownLocations;
    }

    public void setKnownLocations(List<String> knownLocations) {
        this.knownLocations = knownLocations;
    }

    public void addKnownLocation(String location) {
        if (!this.knownLocations.contains(location)) {
            this.knownLocations.add(location);
        }
    }

    public boolean isKnownLocation(String location) {
        return this.knownLocations.contains(location);
    }

    @Override
    public String toString() {
        return String.format("Customer[%s] %s, Location: %s, Avg Amount: $%.2f, Failed Attempts: %d",
                customerId, customerName, homeLocation, averageTransactionAmount, failedAttempts);
    }

    public String toCSV() {
        return String.format("%s,%s,%s,%.2f,%d,%s,%s",
                customerId, customerName, homeLocation, averageTransactionAmount,
                failedAttempts, String.join(";", knownDevices), String.join(";", knownLocations));
    }

    public static Customer fromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 7) {
            return null;
        }
        Customer customer = new Customer();
        customer.setCustomerId(parts[0]);
        customer.setCustomerName(parts[1]);
        customer.setHomeLocation(parts[2]);
        customer.setAverageTransactionAmount(Double.parseDouble(parts[3]));
        customer.setFailedAttempts(Integer.parseInt(parts[4]));

        String[] devices = parts[5].split(";");
        for (String device : devices) {
            if (!device.isEmpty()) {
                customer.addKnownDevice(device);
            }
        }

        String[] locations = parts[6].split(";");
        for (String location : locations) {
            if (!location.isEmpty()) {
                customer.addKnownLocation(location);
            }
        }

        return customer;
    }
}
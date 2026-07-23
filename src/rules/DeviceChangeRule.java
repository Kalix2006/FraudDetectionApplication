package rules;

import model.RuleResult;
import model.Transaction;
import model.Customer;

/**
 * Fraud rule that checks if transaction originates from an unknown device.
 * New devices may indicate unauthorized access.
 */
public class DeviceChangeRule extends FraudRule {

    public DeviceChangeRule() {
        super("Device Change Rule", 20, "Transaction from unknown device");
    }

    @Override
    public RuleResult evaluate(Transaction transaction, Customer customer) {
        if (customer == null) {
            return createResult(false, "No customer data available");
        }

        String deviceId = transaction.getDeviceId();
        boolean isKnownDevice = customer.isKnownDevice(deviceId);

        boolean triggered = !isKnownDevice;
        String message = triggered
            ? String.format("Device '%s' is not in customer's known devices", deviceId)
            : "Device is recognized";

        return createResult(triggered, message);
    }

    @Override
    public int getRiskScore() {
        return baseRiskScore;
    }
}
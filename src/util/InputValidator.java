package util;

import interfaces.Validatable;

/**
 * Utility class for validating user input.
 * Implements Validatable interface for consistent validation.
 */
public class InputValidator implements Validatable {

    private String validationError;

    public InputValidator() {
        this.validationError = "";
    }

    @Override
    public boolean validate(String data) {
        return data != null && !data.trim().isEmpty();
    }

    @Override
    public String getValidationError() {
        return validationError;
    }

    @Override
    public boolean validateRequired(String field, String fieldName) {
        if (field == null || field.trim().isEmpty()) {
            validationError = fieldName + " cannot be empty";
            return false;
        }
        return true;
    }

    @Override
    public boolean validateRange(double value, double min, double max, String fieldName) {
        if (value < min || value > max) {
            validationError = fieldName + " must be between " + min + " and " + max;
            return false;
        }
        return true;
    }

    public boolean validateTransactionId(String transactionId) {
        return validateRequired(transactionId, "Transaction ID");
    }

    public boolean validateCustomerId(String customerId) {
        return validateRequired(customerId, "Customer ID");
    }

    public boolean validateAmount(double amount) {
        if (amount <= 0) {
            validationError = "Amount must be greater than zero";
            return false;
        }
        return true;
    }

    public boolean validateEmail(String email) {
        if (email == null || !email.contains("@")) {
            validationError = "Invalid email format";
            return false;
        }
        return true;
    }

    public boolean validatePhone(String phone) {
        if (phone == null || phone.length() < 10) {
            validationError = "Invalid phone number";
            return false;
        }
        return true;
    }

    public void clearError() {
        validationError = "";
    }
}
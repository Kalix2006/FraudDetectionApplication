package interfaces;

/**
 * Interface for classes that can validate data.
 * Implemented by services that need to validate input data.
 */
public interface Validatable {

    /**
     * Validates the given input data.
     * @param data The data to validate
     * @return true if validation passes
     */
    boolean validate(String data);

    /**
     * Gets the validation error message if validation fails.
     * @return The error message
     */
    String getValidationError();

    /**
     * Validates that a required field is not empty.
     * @param field The field value to check
     * @param fieldName The name of the field for error messages
     * @return true if valid
     */
    boolean validateRequired(String field, String fieldName);

    /**
     * Validates that a numeric value is within acceptable range.
     * @param value The numeric value
     * @param min The minimum allowed value
     * @param max The maximum allowed value
     * @param fieldName The name of the field for error messages
     * @return true if valid
     */
    boolean validateRange(double value, double min, double max, String fieldName);
}
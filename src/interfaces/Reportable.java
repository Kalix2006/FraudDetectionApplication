package interfaces;

import model.FraudReport;
import java.time.LocalDate;

/**
 * Interface for classes that can generate reports.
 * Implemented by services that need to produce fraud analysis reports.
 */
public interface Reportable {

    /**
     * Generates a fraud report for all transactions.
     * @return The generated fraud report
     */
    FraudReport generateReport();

    /**
     * Generates a fraud report for a specific date.
     * @param date The date to generate the report for
     * @return The generated fraud report
     */
    FraudReport generateReport(LocalDate date);

    /**
     * Generates a report for transactions above a risk threshold.
     * @param threshold The risk score threshold
     * @return The generated fraud report
     */
    FraudReport generateHighRiskReport(int threshold);

    /**
     * Exports the report to a file.
     * @param report The report to export
     * @param filePath The file path to export to
     * @return true if export was successful
     */
    boolean exportReport(FraudReport report, String filePath);
}
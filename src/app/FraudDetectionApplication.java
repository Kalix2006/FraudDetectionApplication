package app;

import engine.*;
import model.*;
import repository.*;
import rules.*;
import service.*;
import util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for the Fraud Detection System.
 * Provides a menu-driven CLI interface for fraud analysis operations.
 */
public class FraudDetectionApplication {

    private static Scanner scanner;
    private static ConfigLoader configLoader;
    private static TransactionRepository transactionRepo;
    private static CustomerRepository customerRepo;
    private static TransactionService transactionService;
    private static CustomerService customerService;
    private static AlertService alertService;
    private static ReportService reportService;
    private static RuleEngine ruleEngine;
    private static RiskCalculator riskCalculator;
    private static DecisionEngine decisionEngine;

    public static void main(String[] args) {
        initializeApplication();
        displayMainMenu();
    }

    private static void initializeApplication() {
        scanner = new Scanner(System.in);
        configLoader = new ConfigLoader("src/config/config.properties");

        String txnFile = configLoader.getConfigValue("TRANSACTIONS_FILE", "src/data/transactions.csv");
        String custFile = configLoader.getConfigValue("CUSTOMERS_FILE", "src/data/customers.csv");
        String alertsFile = configLoader.getConfigValue("ALERTS_FILE", "src/data/alerts.log");

        transactionRepo = new TransactionRepository(txnFile);
        customerRepo = new CustomerRepository(custFile);

        transactionService = new TransactionService(transactionRepo);
        customerService = new CustomerService(customerRepo);
        alertService = new AlertService(alertsFile);
        reportService = new ReportService();

        initializeRuleEngine();
    }

    private static void initializeRuleEngine() {
        ruleEngine = new RuleEngine();

        double maxAmount = configLoader.getConfigInt("MAX_AMOUNT", 50000);
        int maxTxnPer10Min = configLoader.getConfigInt("MAX_TXN_PER_10_MIN", 5);
        int maxFailedAttempts = configLoader.getConfigInt("MAX_FAILED_ATTEMPTS", 3);
        int velocityWindow = configLoader.getConfigInt("VELOCITY_WINDOW_MINUTES", 10);

        ruleEngine.addRule(new LargeAmountRule(maxAmount));
        ruleEngine.addRule(new VelocityRule(maxTxnPer10Min, velocityWindow));
        ruleEngine.addRule(new ForeignLocationRule());
        ruleEngine.addRule(new DeviceChangeRule());
        ruleEngine.addRule(new FailedAttemptRule(maxFailedAttempts));
        ruleEngine.addRule(new MerchantRiskRule());

        int highRisk = configLoader.getConfigInt("HIGH_RISK_SCORE", 60);
        int warning = configLoader.getConfigInt("WARNING_SCORE", 30);

        riskCalculator = new RiskCalculator(highRisk, warning);
        decisionEngine = new DecisionEngine(ruleEngine, riskCalculator, alertService);
    }

    private static void displayMainMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n========================");
            System.out.println("FRAUD DETECTION SYSTEM");
            System.out.println("========================");
            System.out.println("1. Add Transaction");
            System.out.println("2. View Transactions");
            System.out.println("3. Run Fraud Analysis");
            System.out.println("4. View Alerts");
            System.out.println("5. Generate Report");
            System.out.println("6. View Customer History");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTransaction();
                    break;
                case "2":
                    viewTransactions();
                    break;
                case "3":
                    runFraudAnalysis();
                    break;
                case "4":
                    viewAlerts();
                    break;
                case "5":
                    generateReport();
                    break;
                case "6":
                    viewCustomerHistory();
                    break;
                case "7":
                    running = false;
                    System.out.println("Thank you for using Fraud Detection System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void addTransaction() {
        System.out.println("\n--- Add New Transaction ---");

        System.out.print("Transaction ID: ");
        String txnId = scanner.nextLine().trim();

        System.out.print("Customer ID: ");
        String customerId = scanner.nextLine().trim();

        System.out.print("Merchant ID: ");
        String merchantId = scanner.nextLine().trim();

        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Location: ");
        String location = scanner.nextLine().trim();

        System.out.print("Device ID: ");
        String deviceId = scanner.nextLine().trim();

        Transaction transaction = new Transaction(
                txnId, customerId, merchantId, amount,
                location, deviceId, LocalDateTime.now()
        );

        transactionService.addTransaction(transaction);
        System.out.println("Transaction added successfully!");
    }

    private static void viewTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n--- All Transactions ---");
        System.out.println("Total: " + transactions.size());
        System.out.println("----------------------------------------");

        for (Transaction txn : transactions) {
            System.out.println(txn);
        }
    }

    private static void runFraudAnalysis() {
        List<Transaction> transactions = transactionService.getAllTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions to analyze.");
            return;
        }

        System.out.println("\n--- Running Fraud Analysis ---");
        System.out.println("Analyzing " + transactions.size() + " transactions...\n");

        int analyzed = 0;
        for (Transaction txn : transactions) {
            if (txn.isAnalyzed()) {
                continue;
            }

            Customer customer = customerService.getCustomer(txn.getCustomerId());
            decisionEngine.analyzeTransaction(txn, customer);
            transactionService.updateTransaction(txn);
            analyzed++;
        }

        System.out.println("Analysis complete! Analyzed " + analyzed + " transactions.");

        System.out.println("\n--- Transaction Status Summary ---");
        List<Transaction> allTxn = transactionService.getAllTransactions();
        int safe = 0, suspicious = 0, fraudulent = 0;

        for (Transaction txn : allTxn) {
            String status = txn.getStatus();
            if ("SAFE".equals(status)) safe++;
            else if ("SUSPICIOUS".equals(status)) suspicious++;
            else if ("FRAUDULENT".equals(status)) fraudulent++;
        }

        System.out.println("SAFE: " + safe);
        System.out.println("SUSPICIOUS: " + suspicious);
        System.out.println("FRAUDULENT: " + fraudulent);
    }

    private static void viewAlerts() {
        List<Alert> alerts = alertService.getAllAlerts();

        if (alerts.isEmpty()) {
            System.out.println("No alerts found.");
            return;
        }

        System.out.println("\n--- All Alerts ---");
        System.out.println("Total: " + alerts.size());
        System.out.println("----------------------------------------");

        for (Alert alert : alerts) {
            System.out.println(alert);
        }
    }

    private static void generateReport() {
        System.out.println("\n--- Generate Report ---");
        System.out.println("1. Daily Fraud Report");
        System.out.println("2. High Risk Transactions Report");
        System.out.print("Choose report type: ");

        String choice = scanner.nextLine().trim();
        List<Transaction> transactions = transactionService.getAllTransactions();
        reportService.setTransactions(transactions);

        if (choice.equals("1")) {
            FraudReport report = reportService.generateReport(LocalDate.now());
            System.out.println("\n" + report);
        } else if (choice.equals("2")) {
            FraudReport report = reportService.generateHighRiskReport(60);
            System.out.println(report.generateHighRiskReport(60));
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private static void viewCustomerHistory() {
        System.out.print("\nEnter Customer ID: ");
        String customerId = scanner.nextLine().trim();

        Customer customer = customerService.getCustomer(customerId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("\n--- Customer Profile ---");
        System.out.println(customer);
        System.out.println("Known Devices: " + customer.getKnownDevices());
        System.out.println("Known Locations: " + customer.getKnownLocations());

        System.out.println("\n--- Transaction History ---");
        List<Transaction> txns = transactionService.getTransactionsByCustomer(customerId);

        if (txns.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction txn : txns) {
                System.out.println(txn);
            }
        }
    }
}
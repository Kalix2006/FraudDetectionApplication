# Rule-Based Fraud Detection Simulator

A production-style Java CLI application for analyzing financial transactions using configurable fraud detection rules. This project demonstrates strong Object-Oriented Programming concepts suitable for software engineering placement preparation.

## Project Overview

This application analyzes financial transactions to determine whether they are SAFE, SUSPICIOUS, or FRAUDULENT. It uses rule-based detection with configurable thresholds, generates alerts, maintains logs, and produces comprehensive reports.

## Features

- **Transaction Management**: Add, view, and analyze financial transactions
- **Rule-Based Detection**: 6 configurable fraud detection rules
- **Risk Scoring**: Calculate aggregate risk scores (0-100+)
- **Alert Generation**: Automatic alerts for suspicious/fraudulent transactions
- **Comprehensive Reporting**: Daily reports, rule statistics, high-risk transaction lists
- **Customer Profile Analysis**: Track known devices and locations
- **CSV Data Storage**: File-based persistence for transactions and customers
- **Menu-Driven CLI**: Interactive command-line interface

## Architecture

This project follows a **Layered Architecture** with clear separation of concerns:

```
src/
├── app/              # Main application entry point
├── model/            # Domain models (Transaction, Customer, Alert, etc.)
├── rules/            # Fraud detection rule implementations
├── engine/           # Rule evaluation and risk calculation
├── service/          # Business logic layer
├── repository/       # Data persistence layer
├── interfaces/       # Contract definitions (OOP abstraction)
├── util/             # Utility classes
├── config/           # Configuration files
└── data/             # CSV data storage
```

## Fraud Detection Rules

| Rule | Condition | Risk Score |
|------|-----------|------------|
| Large Amount | Amount > $50,000 | 30 |
| Velocity | >5 transactions in 10 minutes | 25 |
| Foreign Location | Transaction from unknown location | 35 |
| Device Change | Transaction from unknown device | 20 |
| Failed Attempt | >=3 failed attempts before success | 15 |
| Merchant Risk | Blacklisted merchant | 40 |

## Risk Classification

| Score Range | Status |
|-------------|--------|
| 0-29 | SAFE |
| 30-59 | SUSPICIOUS |
| 60+ | FRAUDULENT |

## How To Run

### Prerequisites
- Java 17 or higher
- No external dependencies required (uses only standard Java libraries)

### Compilation and Execution

```bash
# Navigate to project directory
cd "D:\Java project"

# Compile the project
javac -d out src/app/FraudDetectionApplication.java src/**/*.java

# Run the application
java -cp out app.FraudDetectionApplication
```

### CLI Menu Options

1. **Add Transaction**: Create a new transaction for analysis
2. **View Transactions**: Display all stored transactions
3. **Run Fraud Analysis**: Analyze all transactions against fraud rules
4. **View Alerts**: Display generated fraud alerts
5. **Generate Report**: Create fraud analysis reports
6. **View Customer History**: View customer profiles and transaction history
7. **Exit**: Exit the application

## Sample Output

```
========================
FRAUD DETECTION SYSTEM
========================
1. Add Transaction
2. View Transactions
3. Run Fraud Analysis
4. View Alerts
5. Generate Report
6. View Customer History
7. Exit
Enter Choice: 3

--- Running Fraud Analysis ---
Analyzing 12 transactions...

Analysis complete! Analyzed 12 transactions.

--- Transaction Status Summary ---
SAFE: 8
SUSPICIOUS: 2
FRAUDULENT: 2
```

## OOP Concepts Used

### 1. Encapsulation
All class fields are private with public getters and setters. Example from `Transaction.java`:
```java
private String transactionId;
public String getTransactionId() { return transactionId; }
public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
```

### 2. Abstraction
Abstract base class `FraudRule` defines the contract for all rules:
```java
public abstract class FraudRule {
    public abstract RuleResult evaluate(Transaction transaction, Customer customer);
    public abstract int getRiskScore();
}
```

### 3. Inheritance
All fraud rules extend the abstract `FraudRule` class:
- `LargeAmountRule` extends `FraudRule`
- `VelocityRule` extends `FraudRule`
- `ForeignLocationRule` extends `FraudRule`
- `DeviceChangeRule` extends `FraudRule`
- `FailedAttemptRule` extends `FraudRule`
- `MerchantRiskRule` extends `FraudRule`

### 4. Runtime Polymorphism
The `RuleEngine` evaluates all rules through the parent reference:
```java
for (FraudRule rule : rules) {
    RuleResult result = rule.evaluate(transaction, customer);
}
```

### 5. Compile-Time Polymorphism
Method overloading in `TransactionService`:
```java
public void addTransaction(Transaction transaction)
public void addTransaction()
```

### 6. Interfaces
Defined contracts for key behaviors:
- `Alertable` - For alert generation
- `Reportable` - For report generation
- `Validatable` - For input validation
- `Configurable` - For configuration management

## Future Enhancements

1. **Database Integration**: Add support for SQL databases
2. **Real-time Processing**: Implement streaming for live transaction analysis
3. **Machine Learning**: Add ML-based anomaly detection
4. **Web UI**: Add REST API and web interface
5. **Notification System**: Email/SMS alerts
6. **Audit Logging**: Comprehensive audit trail

## Interview Explanation

### Why Abstraction?
We used an abstract `FraudRule` class to define a common contract for all fraud detection rules. This allows us to add new rules without modifying existing code - just extend the base class and implement the `evaluate()` method.

### Why Inheritance?
Each fraud rule shares common behavior (name, description, risk score) but has unique evaluation logic. Inheritance lets us reuse this common code while allowing each rule to have its own implementation.

### Why Interfaces?
Interfaces like `Alertable` and `Reportable` define clear contracts that can be implemented by any class. This provides flexibility and allows for dependency injection, making the code testable and maintainable.

### Why Polymorphism?
The `RuleEngine` works with any `FraudRule` without knowing the concrete type. This is runtime polymorphism - we call `rule.evaluate()` and Java automatically invokes the correct implementation based on the actual object type.

### Why Encapsulation?
All fields are private with controlled access through getters/setters. This protects data integrity and allows us to add validation or business logic in the future without affecting code that uses these classes.

## Project Structure

```
D:\Java project\
├── README.md
├── src\
│   ├── app\
│   │   └── FraudDetectionApplication.java
│   ├── model\
│   │   ├── Transaction.java
│   │   ├── Customer.java
│   │   ├── RuleResult.java
│   │   ├── FraudReport.java
│   │   └── Alert.java
│   ├── rules\
│   │   ├── FraudRule.java
│   │   ├── LargeAmountRule.java
│   │   ├── VelocityRule.java
│   │   ├── ForeignLocationRule.java
│   │   ├── DeviceChangeRule.java
│   │   ├── FailedAttemptRule.java
│   │   └── MerchantRiskRule.java
│   ├── engine\
│   │   ├── RuleEngine.java
│   │   ├── RiskCalculator.java
│   │   └── DecisionEngine.java
│   ├── service\
│   │   ├── TransactionService.java
│   │   ├── CustomerService.java
│   │   ├── AlertService.java
│   │   └── ReportService.java
│   ├── repository\
│   │   ├── TransactionRepository.java
│   │   └── CustomerRepository.java
│   ├── interfaces\
│   │   ├── Alertable.java
│   │   ├── Reportable.java
│   │   ├── Validatable.java
│   │   └── Configurable.java
│   ├── util\
│   │   ├── FileUtil.java
│   │   ├── DateTimeUtil.java
│   │   ├── ConfigLoader.java
│   │   └── InputValidator.java
│   ├── config\
│   │   └── config.properties
│   └── data\
│       ├── transactions.csv
│       ├── customers.csv
│       └── alerts.log
```

---

*Built with Java 17 - Ready for Software Engineering Placements 2026*
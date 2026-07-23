# UML Class Diagram

## Domain Models

```
+---------------------------------------+
|            Transaction                |
+---------------------------------------+
| - transactionId: String             |
| - customerId: String                 |
| - merchantId: String                |
| - amount: double                     |
| - location: String                   |
| - deviceId: String                  |
| - transactionTime: LocalDateTime     |
| - status: String                    |
| - analyzed: boolean                 |
| - riskScore: int                    |
+---------------------------------------+
| + getTransactionId(): String        |
| + setTransactionId(String)          |
| + getCustomerId(): String            |
| + setCustomerId(String)              |
| + getAmount(): double                |
| + setAmount(double)                  |
| + toCSV(): String                     |
| + fromCSV(String): Transaction       |
+---------------------------------------+

+---------------------------------------+
|              Customer                |
+---------------------------------------+
| - customerId: String                 |
| - customerName: String              |
| - homeLocation: String               |
| - knownDevices: List<String>        |
| - averageTransactionAmount: double  |
| - failedAttempts: int               |
| - knownLocations: List<String>      |
+---------------------------------------+
| + getCustomerId(): String           |
| + addKnownDevice(String)            |
| + isKnownDevice(String): boolean    |
| + incrementFailedAttempts()         |
| + isKnownLocation(String): boolean |
+---------------------------------------+
```

## Fraud Rules Hierarchy

```
              <<abstract>>
           +----------------+
           |   FraudRule    |
           +----------------+
           | - ruleName     |
           | - baseRiskScore|
           | - description |
           +----------------+
           | + evaluate()  |
           | + getRiskScore()|
           | + getRuleName()|
           +----------------+
                   ^
       +-----------+-----------+---------------+---------------+
       |           |           |               |               |
   +---+---+   +---+---+   +-------+----+ +-------+----+ +----------+-----+
   |Large  |   |Velocity    |Foreign      | |Device     | |Failed    | |Merchant|
   |Amount |   |Rule        |Location     | |Change     | |Attempt  | |Risk    |
   |Rule   |   |            |Rule         | |Rule       | |Rule     | |Rule    |
   +-------+   +------------+-------------+-------------+------------+----------+
```

## Engine Classes

```
+---------------------------------------+
|            RuleEngine                |
+---------------------------------------+
| - rules: List<FraudRule>             |
+---------------------------------------+
| + addRule(FraudRule)                 |
| + evaluateRules(Transaction,       |
|                 Customer)            |
| + getRules(): List<FraudRule>       |
+---------------------------------------+

+---------------------------------------+
|          RiskCalculator              |
+---------------------------------------+
| - highRiskThreshold: int              |
| - warningThreshold: int               |
+---------------------------------------+
| + calculateTotalRiskScore(List)      |
| + determineRiskStatus(int): String  |
| + isHighRisk(int): boolean           |
+---------------------------------------+

+---------------------------------------+
|          DecisionEngine               |
+---------------------------------------+
| - ruleEngine: RuleEngine             |
| - riskCalculator: RiskCalculator    |
| - alertService: AlertService         |
+---------------------------------------+
| + analyzeTransaction(Transaction,   |
|                      Customer)        |
+---------------------------------------+
```

## Package Dependencies

```
    +------------------------+
    |         app            |
    | FraudDetectionApp     |
    +-----------+----------+
                |
                v
    +-----------+-----------+------------+
    |           |           |            |
    v           v           v            v
+-------+  +--------+  +---------+  +--------+
|service|  | engine |  | repository|  | model |
+-------+  +--------+  +---------+  +--------+
    |           |           |
    v           v           v
+-------+  +--------+  +---------+
|interfaces| | rules |  |  util  |
+-------+  +--------+  +---------+
```

---

# Sequence Diagram: Fraud Analysis Flow

```
┌─────────────┐    ┌──────────┐    ┌───────────┐    ┌─────────────┐
│    User     │    │  App     │    │ Decision  │    │  RuleEngine │
│             │    │          │    │  Engine   │    │             │
└─────┬───────┘    └────┬─────┘    └─────┬─────┘    └──────┬──────┘
      │                 │                │                 │
      │  3. Run Analysis│                │                 │
      │────────────────>│                │                 │
      │                 │                │                 │
      │                 │ analyzeTransaction()            │
      │                 │───────────────>│                 │
      │                 │                │                 │
      │                 │                │ evaluateAllRules()
      │                 │                │───────────────>│
      │                 │                │                │
      │                 │                │   RuleResult   │
      │                 │                │<───────────────│
      │                 │                │                 │
      │                 │  RiskCalculator                   │
      │                 │<───────────────>                 │
      │                 │                │                 │
      │                 │  calculateTotalRiskScore()       │
      │                 │                │                 │
      │                 │  determineRiskStatus()          │
      │                 │                │                 │
      │                 │  AlertService                   │
      │                 │<───────────────>                 │
      │                 │                │                 │
      │                 │  createAlert()                  │
      │                 │                │                 │
      │   Results       │                │                 │
      │<────────────────│                │                 │
      │                 │                │                 │
```

---

# Sequence Diagram: Add Transaction Flow

```
┌─────────────┐    ┌──────────┐    ┌──────────────┐    ┌───────────┐
│    User     │    │  App     │    │Transaction   │    │ Repository|
│             │    │          │    │   Service    │    │           │
└─────┬───────┘    └────┬─────┘    └──────┬───────┘    └─────┬─────┘
      │                 │                │                   │
      │ 1. Add Txn     │                │                   │
      │────────────────>│                │                   │
      │                 │                │                   │
      │                 │ addTransaction()                 │
      │                 │───────────────────────────────────>│
      │                 │                │                   │
      │                 │                │    Save to CSV    │
      │                 │                │                   │
      │                 │                │   Confirmation   │
      │                 │<───────────────────────────────────│
      │                 │                │                   │
      │   Success      │                │                   │
      │<────────────────│                │                   │
      │                 │                │                   │
```
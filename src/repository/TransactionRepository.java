package repository;

import model.Transaction;
import util.FileUtil;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repository for managing Transaction data.
 * Handles persistence of transactions to CSV file.
 */
public class TransactionRepository {

    private List<Transaction> transactions;
    private String filePath;

    public TransactionRepository(String filePath) {
        this.filePath = filePath;
        this.transactions = new ArrayList<>();
        loadTransactions();
    }

    public void loadTransactions() {
        transactions.clear();
        FileUtil.createFileIfNotExists(filePath);

        List<String> lines = FileUtil.readLines(filePath);
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (!line.isEmpty()) {
                Transaction txn = Transaction.fromCSV(line);
                if (txn != null) {
                    transactions.add(txn);
                }
            }
        }
    }

    public void saveTransactions() {
        List<String> lines = new ArrayList<>();
        lines.add("transactionId,customerId,merchantId,amount,location,deviceId,transactionTime,status");

        for (Transaction txn : transactions) {
            lines.add(txn.toCSV());
        }

        FileUtil.writeLines(filePath, lines);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        saveTransactions();
    }

    public void updateTransaction(Transaction transaction) {
        for (int i = 0; i < transactions.size(); i++) {
            if (transactions.get(i).getTransactionId().equals(transaction.getTransactionId())) {
                transactions.set(i, transaction);
                break;
            }
        }
        saveTransactions();
    }

    public Transaction findById(String transactionId) {
        return transactions.stream()
                .filter(t -> t.getTransactionId().equals(transactionId))
                .findFirst()
                .orElse(null);
    }

    public List<Transaction> findByCustomerId(String customerId) {
        return transactions.stream()
                .filter(t -> t.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    public List<Transaction> findByDate(LocalDate date) {
        return transactions.stream()
                .filter(t -> t.getTransactionTime().toLocalDate().equals(date))
                .collect(Collectors.toList());
    }

    public List<Transaction> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return transactions.stream()
                .filter(t -> !t.getTransactionTime().isBefore(start) && !t.getTransactionTime().isAfter(end))
                .collect(Collectors.toList());
    }

    public List<Transaction> findByStatus(String status) {
        return transactions.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    public List<Transaction> findRecentTransactions(String customerId, LocalDateTime since) {
        return transactions.stream()
                .filter(t -> t.getCustomerId().equals(customerId))
                .filter(t -> t.getTransactionTime().isAfter(since))
                .collect(Collectors.toList());
    }

    public void deleteTransaction(String transactionId) {
        transactions.removeIf(t -> t.getTransactionId().equals(transactionId));
        saveTransactions();
    }

    public int count() {
        return transactions.size();
    }
}
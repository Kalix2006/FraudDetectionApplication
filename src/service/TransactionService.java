package service;

import model.Transaction;
import repository.TransactionRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Service layer for Transaction operations.
 * Provides business logic for transaction management.
 */
public class TransactionService {

    private TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void addTransaction(Transaction transaction) {
        transactionRepository.addTransaction(transaction);
    }

    public void addTransaction() {
        transactionRepository.addTransaction(new Transaction());
    }

    public Transaction getTransaction(String transactionId) {
        return transactionRepository.findById(transactionId);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsByCustomer(String customerId) {
        return transactionRepository.findByCustomerId(customerId);
    }

    public List<Transaction> getTransactionsByDate(LocalDate date) {
        return transactionRepository.findByDate(date);
    }

    public List<Transaction> getTransactionsByStatus(String status) {
        return transactionRepository.findByStatus(status);
    }

    public List<Transaction> getRecentTransactions(String customerId, int minutes) {
        LocalDateTime since = LocalDateTime.now().minusMinutes(minutes);
        return transactionRepository.findRecentTransactions(customerId, since);
    }

    public void updateTransaction(Transaction transaction) {
        transactionRepository.updateTransaction(transaction);
    }

    public void deleteTransaction(String transactionId) {
        transactionRepository.deleteTransaction(transactionId);
    }

    public void reloadTransactions() {
        transactionRepository.loadTransactions();
    }

    public int getTransactionCount() {
        return transactionRepository.count();
    }
}
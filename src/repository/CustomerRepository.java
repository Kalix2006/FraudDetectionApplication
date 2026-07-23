package repository;

import model.Customer;
import util.FileUtil;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository for managing Customer data.
 * Handles persistence of customers to CSV file.
 */
public class CustomerRepository {

    private List<Customer> customers;
    private String filePath;

    public CustomerRepository(String filePath) {
        this.filePath = filePath;
        this.customers = new ArrayList<>();
        loadCustomers();
    }

    public void loadCustomers() {
        customers.clear();
        FileUtil.createFileIfNotExists(filePath);

        List<String> lines = FileUtil.readLines(filePath);
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (!line.isEmpty()) {
                Customer customer = Customer.fromCSV(line);
                if (customer != null) {
                    customers.add(customer);
                }
            }
        }
    }

    public void saveCustomers() {
        List<String> lines = new ArrayList<>();
        lines.add("customerId,customerName,homeLocation,averageTransactionAmount,failedAttempts,knownDevices,knownLocations");

        for (Customer customer : customers) {
            lines.add(customer.toCSV());
        }

        FileUtil.writeLines(filePath, lines);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        saveCustomers();
    }

    public void updateCustomer(Customer customer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId().equals(customer.getCustomerId())) {
                customers.set(i, customer);
                break;
            }
        }
        saveCustomers();
    }

    public Customer findById(String customerId) {
        return customers.stream()
                .filter(c -> c.getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customers);
    }

    public void deleteCustomer(String customerId) {
        customers.removeIf(c -> c.getCustomerId().equals(customerId));
        saveCustomers();
    }

    public int count() {
        return customers.size();
    }
}
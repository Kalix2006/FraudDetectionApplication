package service;

import model.Customer;
import repository.CustomerRepository;
import java.util.List;

/**
 * Service layer for Customer operations.
 * Provides business logic for customer management.
 */
public class CustomerService {

    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void addCustomer(Customer customer) {
        customerRepository.addCustomer(customer);
    }

    public Customer getCustomer(String customerId) {
        return customerRepository.findById(customerId);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public void updateCustomer(Customer customer) {
        customerRepository.updateCustomer(customer);
    }

    public void deleteCustomer(String customerId) {
        customerRepository.deleteCustomer(customerId);
    }

    public void addKnownDevice(String customerId, String deviceId) {
        Customer customer = getCustomer(customerId);
        if (customer != null) {
            customer.addKnownDevice(deviceId);
            customerRepository.updateCustomer(customer);
        }
    }

    public void addKnownLocation(String customerId, String location) {
        Customer customer = getCustomer(customerId);
        if (customer != null) {
            customer.addKnownLocation(location);
            customerRepository.updateCustomer(customer);
        }
    }

    public void incrementFailedAttempts(String customerId) {
        Customer customer = getCustomer(customerId);
        if (customer != null) {
            customer.incrementFailedAttempts();
            customerRepository.updateCustomer(customer);
        }
    }

    public void resetFailedAttempts(String customerId) {
        Customer customer = getCustomer(customerId);
        if (customer != null) {
            customer.resetFailedAttempts();
            customerRepository.updateCustomer(customer);
        }
    }

    public void reloadCustomers() {
        customerRepository.loadCustomers();
    }

    public int getCustomerCount() {
        return customerRepository.count();
    }
}
package bt4.presentation;

import bt4.dao.OrderManager;
import bt4.entity.Customer;
import bt4.entity.Order;
import bt4.entity.Product;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final OrderManager orderManager = new OrderManager();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();

            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addProduct();
                        break;

                    case 2:
                        addCustomer();
                        break;

                    case 3:
                        updateCustomer();
                        break;

                    case 4:
                        createOrder();
                        break;

                    case 5:
                        listAllOrders();
                        break;

                    case 6:
                        getOrderByCustomer();
                        break;

                    case 7:
                        listAllProducts();
                        break;

                    case 8:
                        listAllCustomers();
                        break;

                    case 0:
                        System.out.println("Exit program.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
                choice = -1;
            }

        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n========== SHOP ORDER MANAGEMENT MENU ==========");
        System.out.println("1. Add product");
        System.out.println("2. Add customer");
        System.out.println("3. Update customer");
        System.out.println("4. Create order");
        System.out.println("5. List all orders");
        System.out.println("6. Get orders by customer");
        System.out.println("7. List all products");
        System.out.println("8. List all customers");
        System.out.println("0. Exit");
        System.out.println("================================================");
    }

    private static void addProduct() {
        try {
            System.out.print("Enter product name: ");
            String name = sc.nextLine();

            System.out.print("Enter product price: ");
            double price = Double.parseDouble(sc.nextLine());

            if (name.trim().isEmpty()) {
                System.out.println("Product name cannot be empty!");
                return;
            }

            if (price <= 0) {
                System.out.println("Product price must be greater than 0!");
                return;
            }

            Product product = new Product(name, price);

            boolean result = orderManager.addProduct(product);

            if (result) {
                System.out.println("Product added successfully!");
            } else {
                System.out.println("Failed to add product!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Product price must be a valid number!");
        }
    }

    private static void addCustomer() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter customer email: ");
        String email = sc.nextLine();

        if (name.trim().isEmpty() || email.trim().isEmpty()) {
            System.out.println("Customer name and email cannot be empty!");
            return;
        }

        Customer customer = new Customer(name, email);

        boolean result = orderManager.addCustomer(customer);

        if (result) {
            System.out.println("Customer added successfully!");
        } else {
            System.out.println("Failed to add customer!");
        }
    }

    private static void updateCustomer() {
        try {
            System.out.print("Enter customer ID to update: ");
            int customerId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter new customer name: ");
            String name = sc.nextLine();

            System.out.print("Enter new customer email: ");
            String email = sc.nextLine();

            if (name.trim().isEmpty() || email.trim().isEmpty()) {
                System.out.println("Customer name and email cannot be empty!");
                return;
            }

            Customer customer = new Customer(name, email);

            boolean result = orderManager.updateCustomer(customerId, customer);

            if (result) {
                System.out.println("Customer updated successfully!");
            } else {
                System.out.println("Failed to update customer!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Customer ID must be a number!");
        }
    }

    private static void createOrder() {
        try {
            System.out.print("Enter customer ID: ");
            int customerId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter order date yyyy-mm-dd: ");
            LocalDate orderDate = LocalDate.parse(sc.nextLine());

            System.out.print("Enter total amount: ");
            double totalAmount = Double.parseDouble(sc.nextLine());

            if (totalAmount <= 0) {
                System.out.println("Total amount must be greater than 0!");
                return;
            }

            Order order = new Order(customerId, orderDate, totalAmount);

            boolean result = orderManager.createOrder(order);

            if (result) {
                System.out.println("Order created successfully!");
            } else {
                System.out.println("Failed to create order!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Customer ID and total amount must be valid numbers!");
        } catch (Exception e) {
            System.out.println("Invalid date format. Please use yyyy-mm-dd.");
        }
    }

    private static void listAllOrders() {
        List<String> orders = orderManager.listAllOrders();

        System.out.println("\n================ ORDER LIST ================");
        printOrderHeader();

        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        for (String order : orders) {
            System.out.println(order);
        }
    }

    private static void getOrderByCustomer() {
        try {
            System.out.print("Enter customer ID: ");
            int customerId = Integer.parseInt(sc.nextLine());

            List<String> orders = orderManager.getOrderByCustomer(customerId);

            System.out.println("\n================ CUSTOMER ORDERS ================");
            printOrderHeader();

            if (orders.isEmpty()) {
                System.out.println("No orders found.");
                return;
            }

            for (String order : orders) {
                System.out.println(order);
            }

        } catch (NumberFormatException e) {
            System.out.println("Customer ID must be a number!");
        }
    }

    private static void listAllProducts() {
        List<Product> products = orderManager.listAllProducts();

        System.out.println("\n================ PRODUCT LIST ================");
        System.out.printf("%-5s %-30s %-10s%n", "ID", "Name", "Price");
        System.out.println("------------------------------------------------");

        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }

    private static void listAllCustomers() {
        List<Customer> customers = orderManager.listAllCustomers();

        System.out.println("\n================ CUSTOMER LIST ================");
        System.out.printf("%-5s %-25s %-30s%n", "ID", "Name", "Email");
        System.out.println("--------------------------------------------------------------");

        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customers) {
            System.out.printf(
                    "%-5d %-25s %-30s%n",
                    customer.getId(),
                    customer.getName(),
                    customer.getEmail()
            );
        }
    }

    private static void printOrderHeader() {
        System.out.printf(
                "%-5s %-25s %-30s %-15s %-10s%n",
                "ID", "Customer name", "Email", "Order date", "Total"
        );
        System.out.println("------------------------------------------------------------------------------------------");
    }
}
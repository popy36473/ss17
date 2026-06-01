package bt4.dao;

import bt4.db.DBUtility;
import bt4.entity.Customer;
import bt4.entity.Order;
import bt4.entity.Product;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    public boolean addProduct(Product product) {
        boolean flag = false;

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            if (isDuplicateProduct(product.getName())) {
                System.out.println("Product name already exists.");
                return false;
            }

            con = DBUtility.openConnection();

            String sql = "INSERT INTO products(name, price) VALUES (?, ?)";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, product.getName());
            pstmt.setDouble(2, product.getPrice());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                flag = true;
            }

        } catch (SQLException e) {
            System.out.println("Add product error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return flag;
    }

    public boolean addCustomer(Customer customer) {
        boolean flag = false;

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBUtility.openConnection();

            String sql = "INSERT INTO customers(name, email) VALUES (?, ?)";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                flag = true;
            }

        } catch (SQLException e) {
            System.out.println("Add customer error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, pstmt, con);
        }

        return flag;
    }

    public boolean updateCustomer(int customerId, Customer customer) {
        boolean flag = false;

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            if (!isCustomerExists(customerId)) {
                System.out.println("Customer does not exist.");
                return false;
            }

            con = DBUtility.openConnection();

            String sql = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setInt(3, customerId);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                flag = true;
            }

        } catch (SQLException e) {
            System.out.println("Update customer error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, pstmt, con);
        }

        return flag;
    }

    public boolean createOrder(Order order) {
        boolean flag = false;

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            if (!isCustomerExists(order.getCustomerId())) {
                System.out.println("Customer does not exist.");
                return false;
            }

            con = DBUtility.openConnection();

            String sql = "INSERT INTO orders(customer_id, order_date, total_amount) VALUES (?, ?, ?)";
            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, order.getCustomerId());
            pstmt.setDate(2, Date.valueOf(order.getOrderDate()));
            pstmt.setDouble(3, order.getTotalAmount());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                flag = true;
            }

        } catch (SQLException e) {
            System.out.println("Create order error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, pstmt, con);
        }

        return flag;
    }

    public List<String> listAllOrders() {
        List<String> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = """
                    SELECT o.id, c.name AS customer_name, c.email, o.order_date, o.total_amount
                    FROM orders o
                    JOIN customers c ON o.customer_id = c.id
                    ORDER BY o.id
                    """;

            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                String row = String.format(
                        "%-5d %-25s %-30s %-15s %-10.2f",
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        rs.getString("email"),
                        rs.getDate("order_date"),
                        rs.getDouble("total_amount")
                );

                list.add(row);
            }

        } catch (SQLException e) {
            System.out.println("List orders error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return list;
    }

    public List<String> getOrderByCustomer(int customerId) {
        List<String> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            if (!isCustomerExists(customerId)) {
                System.out.println("Customer does not exist.");
                return list;
            }

            con = DBUtility.openConnection();

            String sql = """
                    SELECT o.id, c.name AS customer_name, c.email, o.order_date, o.total_amount
                    FROM orders o
                    JOIN customers c ON o.customer_id = c.id
                    WHERE c.id = ?
                    ORDER BY o.id
                    """;

            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, customerId);

            rs = pstmt.executeQuery();

            while (rs.next()) {
                String row = String.format(
                        "%-5d %-25s %-30s %-15s %-10.2f",
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        rs.getString("email"),
                        rs.getDate("order_date"),
                        rs.getDouble("total_amount")
                );

                list.add(row);
            }

        } catch (SQLException e) {
            System.out.println("Get order by customer error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return list;
    }

    public List<Product> listAllProducts() {
        List<Product> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT * FROM products ORDER BY id";
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Product product = new Product();

                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));

                list.add(product);
            }

        } catch (SQLException e) {
            System.out.println("List products error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return list;
    }

    public List<Customer> listAllCustomers() {
        List<Customer> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT * FROM customers ORDER BY id";
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer();

                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("name"));
                customer.setEmail(rs.getString("email"));

                list.add(customer);
            }

        } catch (SQLException e) {
            System.out.println("List customers error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return list;
    }

    private boolean isDuplicateProduct(String productName) {
        boolean exists = false;

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT id FROM products WHERE LOWER(name) = LOWER(?)";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, productName);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (SQLException e) {
            System.out.println("Check duplicate product error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return exists;
    }

    private boolean isCustomerExists(int customerId) {
        boolean exists = false;

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT id FROM customers WHERE id = ?";
            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, customerId);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (SQLException e) {
            System.out.println("Check customer exists error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return exists;
    }
}
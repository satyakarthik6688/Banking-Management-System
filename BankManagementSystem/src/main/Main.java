package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import connection.DBConnection;
import model.Customer;

public class CustomerDAO {

    // Create Account
    public boolean createAccount(Customer customer) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO customer(customer_name, account_type, mobile, address, balance) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getAccountType());
            ps.setString(3, customer.getMobile());
            ps.setString(4, customer.getAddress());
            ps.setDouble(5, customer.getBalance());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Customers
    public ArrayList<Customer> getAllCustomers() {

        ArrayList<Customer> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customer";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Customer customer = new Customer();

                customer.setAccountNo(rs.getInt("account_no"));
                customer.setCustomerName(rs.getString("customer_name"));
                customer.setAccountType(rs.getString("account_type"));
                customer.setMobile(rs.getString("mobile"));
                customer.setAddress(rs.getString("address"));
                customer.setBalance(rs.getDouble("balance"));

                list.add(customer);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
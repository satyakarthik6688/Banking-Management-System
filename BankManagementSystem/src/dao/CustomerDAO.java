package dao;

import java.sql.ResultSet;
import java.util.ArrayList;

import java.sql.Connection;
import java.sql.PreparedStatement;

import connection.DBConnection;
import model.Customer;

public class CustomerDAO {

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
}
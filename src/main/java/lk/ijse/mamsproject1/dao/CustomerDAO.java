package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private customer map(ResultSet rs) throws SQLException {
        return new customer(rs.getString("customer_id"), rs.getString("name"), rs.getString("phone"), rs.getString("gender"), rs.getString("email"));
    }

    public List<customer> getAll() throws SQLException {
        List<customer> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM customer ORDER BY customer_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(customer o) throws SQLException {
        String sql = "INSERT INTO customer (customer_id, name, phone, gender, email) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getCustomerId());
            ps.setString(2, o.getName());
            ps.setString(3, o.getPhone());
            ps.setString(4, o.getGender());
            ps.setString(5, o.getEmail());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(customer o) throws SQLException {
        String sql = "UPDATE customer SET name = ?, phone = ?, gender = ?, email = ? WHERE customer_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getName());
            ps.setString(2, o.getPhone());
            ps.setString(3, o.getGender());
            ps.setString(4, o.getEmail());
            ps.setString(5, o.getCustomerId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM customer WHERE customer_id = ?")) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

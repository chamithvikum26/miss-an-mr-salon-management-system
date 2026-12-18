package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.service;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private service map(ResultSet rs) throws SQLException {
        return new service(rs.getInt("service_id"), rs.getInt("category_id"), rs.getString("name"), rs.getDouble("price"), rs.getInt("duration"));
    }

    public List<service> getAll() throws SQLException {
        List<service> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM service ORDER BY service_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(service o) throws SQLException {
        String sql = "INSERT INTO service (category_id, name, price, duration) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, o.getCategoryId());
            ps.setString(2, o.getName());
            ps.setDouble(3, o.getPrice());
            ps.setInt(4, o.getDuration());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(service o) throws SQLException {
        String sql = "UPDATE service SET category_id = ?, name = ?, price = ?, duration = ? WHERE service_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, o.getCategoryId());
            ps.setString(2, o.getName());
            ps.setDouble(3, o.getPrice());
            ps.setInt(4, o.getDuration());
            ps.setInt(5, o.getServiceId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM service WHERE service_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

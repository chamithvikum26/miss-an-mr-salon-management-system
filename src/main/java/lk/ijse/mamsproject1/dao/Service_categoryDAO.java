package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.service_category;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Service_categoryDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private service_category map(ResultSet rs) throws SQLException {
        return new service_category(rs.getInt("category_id"), rs.getString("name"));
    }

    public List<service_category> getAll() throws SQLException {
        List<service_category> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM service_category ORDER BY category_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(service_category o) throws SQLException {
        String sql = "INSERT INTO service_category (name) VALUES (?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getName());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(service_category o) throws SQLException {
        String sql = "UPDATE service_category SET name = ? WHERE category_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getName());
            ps.setInt(2, o.getCategoryId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM service_category WHERE category_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

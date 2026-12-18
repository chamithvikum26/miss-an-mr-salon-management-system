package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.branch;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BranchDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private branch map(ResultSet rs) throws SQLException {
        return new branch(rs.getString("branch_id"), rs.getString("name"), rs.getString("location"), rs.getString("phone"));
    }

    public List<branch> getAll() throws SQLException {
        List<branch> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM branch ORDER BY branch_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(branch o) throws SQLException {
        String sql = "INSERT INTO branch (branch_id, name, location, phone) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getBranchId());
            ps.setString(2, o.getName());
            ps.setString(3, o.getLocation());
            ps.setString(4, o.getPhone());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(branch o) throws SQLException {
        String sql = "UPDATE branch SET name = ?, location = ?, phone = ? WHERE branch_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getName());
            ps.setString(2, o.getLocation());
            ps.setString(3, o.getPhone());
            ps.setString(4, o.getBranchId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM branch WHERE branch_id = ?")) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

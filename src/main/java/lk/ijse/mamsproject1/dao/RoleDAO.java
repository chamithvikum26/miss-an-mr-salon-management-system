package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.role;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private role map(ResultSet rs) throws SQLException {
        return new role(rs.getString("role_id"), rs.getString("role_name"));
    }

    public List<role> getAll() throws SQLException {
        List<role> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM role ORDER BY role_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(role o) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("INSERT INTO role (role_id, role_name) VALUES (?, ?)")) {
            ps.setString(1, o.getRoleId());
            ps.setString(2, o.getRoleName());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(role o) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("UPDATE role SET role_name = ? WHERE role_id = ?")) {
            ps.setString(1, o.getRoleName());
            ps.setString(2, o.getRoleId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM role WHERE role_id = ?")) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
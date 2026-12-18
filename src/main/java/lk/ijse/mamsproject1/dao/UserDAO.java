package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.user;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private user map(ResultSet rs) throws SQLException {
        return new user(rs.getInt("user_id"), rs.getString("role_id"), rs.getString("branch_id"), rs.getString("username"), rs.getString("password_hash"));
    }

    public List<user> getAll() throws SQLException {
        List<user> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM user ORDER BY user_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(user o) throws SQLException {
        String sql = "INSERT INTO user (role_id, branch_id, username, password_hash) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getRoleId());
            ps.setString(2, o.getBranchId());
            ps.setString(3, o.getUsername());
            ps.setString(4, o.getPasswordHash());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(user o) throws SQLException {
        String sql = "UPDATE user SET role_id = ?, branch_id = ?, username = ?, password_hash = ? WHERE user_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getRoleId());
            ps.setString(2, o.getBranchId());
            ps.setString(3, o.getUsername());
            ps.setString(4, o.getPasswordHash());
            ps.setInt(5, o.getUserId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM user WHERE user_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private employee map(ResultSet rs) throws SQLException {
        return new employee(rs.getInt("employee_id"), rs.getString("branch_id"), rs.getString("name"), rs.getString("job_role"), rs.getString("phone"), rs.getString("hire_date"));
    }

    public List<employee> getAll() throws SQLException {
        List<employee> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM employee ORDER BY employee_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(employee o) throws SQLException {
        String sql = "INSERT INTO employee (branch_id, name, job_role, phone, hire_date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getBranchId());
            ps.setString(2, o.getName());
            ps.setString(3, o.getJobRole());
            ps.setString(4, o.getPhone());
            ps.setString(5, o.getDate());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(employee o) throws SQLException {
        String sql = "UPDATE employee SET branch_id = ?, name = ?, job_role = ?, phone = ?, hire_date = ? WHERE employee_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getBranchId());
            ps.setString(2, o.getName());
            ps.setString(3, o.getJobRole());
            ps.setString(4, o.getPhone());
            ps.setString(5, o.getDate());
            ps.setInt(6, o.getEmployeeId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM employee WHERE employee_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

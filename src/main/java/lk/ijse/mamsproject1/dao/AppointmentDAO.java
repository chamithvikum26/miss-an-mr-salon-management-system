package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.appointment;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**DATETIME*/
public class AppointmentDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private appointment map(ResultSet rs) throws SQLException {
        return new appointment(rs.getInt("appointment_id"), rs.getString("customer_id"),
                rs.getString("branch_id"), rs.getInt("employee_id"),
                rs.getString("d"), rs.getString("t"), rs.getString("status"));
    }

    public List<appointment> getAll() throws SQLException {
        List<appointment> list = new ArrayList<>();
        String sql = "SELECT appointment_id, customer_id, branch_id, employee_id, "
                + "DATE_FORMAT(date_time, '%Y-%m-%d') AS d, DATE_FORMAT(date_time, '%H:%i:%s') AS t, status "
                + "FROM appointment ORDER BY appointment_id";
        try (PreparedStatement ps = con().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(appointment o) throws SQLException {
        String sql = "INSERT INTO appointment (customer_id, branch_id, employee_id, date_time, status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getCustomerId());
            ps.setString(2, o.getBranchId());
            ps.setInt(3, o.getEmployee());
            ps.setString(4, o.getDate() + " " + o.getTime());
            ps.setString(5, o.getStatus());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(appointment o) throws SQLException {
        String sql = "UPDATE appointment SET customer_id = ?, branch_id = ?, employee_id = ?, date_time = ?, status = ? WHERE appointment_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, o.getCustomerId());
            ps.setString(2, o.getBranchId());
            ps.setInt(3, o.getEmployee());
            ps.setString(4, o.getDate() + " " + o.getTime());
            ps.setString(5, o.getStatus());
            ps.setInt(6, o.getAppointmentId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM appointment WHERE appointment_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
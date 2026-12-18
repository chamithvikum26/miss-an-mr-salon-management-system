package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.appointment_service;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Appointment_serviceDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private appointment_service map(ResultSet rs) throws SQLException {
        return new appointment_service(rs.getInt("appointment_id"), rs.getInt("service_id"));
    }

    public List<appointment_service> getAll() throws SQLException {
        List<appointment_service> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM appointment_service ORDER BY appointment_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(appointment_service o) throws SQLException {
        String sql = "INSERT INTO appointment_service (appointment_id, service_id) VALUES (?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, o.getAppointmentId());
            ps.setInt(2, o.getServiceId());
            return ps.executeUpdate() > 0;
        }
    }

    /** Replaces the service of an existing link (old pair -> new pair). */
    public boolean update(appointment_service oldValue, appointment_service newValue) throws SQLException {
        String sql = "UPDATE appointment_service SET appointment_id = ?, service_id = ? WHERE appointment_id = ? AND service_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, newValue.getAppointmentId());
            ps.setInt(2, newValue.getServiceId());
            ps.setInt(3, oldValue.getAppointmentId());
            ps.setInt(4, oldValue.getServiceId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(appointment_service o) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM appointment_service WHERE appointment_id = ? AND service_id = ?")) {
            ps.setInt(1, o.getAppointmentId());
            ps.setInt(2, o.getServiceId());
            return ps.executeUpdate() > 0;
        }
    }
}

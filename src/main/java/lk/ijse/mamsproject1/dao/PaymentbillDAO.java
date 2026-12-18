package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.paymentbill;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentbillDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private paymentbill map(ResultSet rs) throws SQLException {
        return new paymentbill(rs.getInt("bill_id"), rs.getInt("appointment_id"), rs.getDouble("total_amount"), rs.getString("payment_method"), rs.getString("paid_at"));
    }

    public List<paymentbill> getAll() throws SQLException {
        List<paymentbill> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM payment_bill ORDER BY bill_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(paymentbill o) throws SQLException {
        String sql = "INSERT INTO payment_bill (appointment_id, total_amount, payment_method, paid_at) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, o.getAppointmentId());
            ps.setDouble(2, o.getTotalAmount());
            ps.setString(3, o.getPaymentMethod());
            ps.setString(4, o.getPaidAt());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(paymentbill o) throws SQLException {
        String sql = "UPDATE payment_bill SET appointment_id = ?, total_amount = ?, payment_method = ?, paid_at = ? WHERE bill_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, o.getAppointmentId());
            ps.setDouble(2, o.getTotalAmount());
            ps.setString(3, o.getPaymentMethod());
            ps.setString(4, o.getPaidAt());
            ps.setInt(5, o.getBillId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM payment_bill WHERE bill_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

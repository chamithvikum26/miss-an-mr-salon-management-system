package lk.ijse.mamsproject1.dao;

import lk.ijse.mamsproject1.db.DBConnection;
import lk.ijse.mamsproject1.model.work_schedule;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Work_scheduleDAO {

    private Connection con() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }

    private work_schedule map(ResultSet rs) throws SQLException {
        return new work_schedule(rs.getInt("schedule_id"), rs.getInt("employee_id"), rs.getString("start_time"), rs.getString("end_time"));
    }

    public List<work_schedule> getAll() throws SQLException {
        List<work_schedule> list = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM work_schedule ORDER BY schedule_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public boolean save(work_schedule o) throws SQLException {
        String sql = "INSERT INTO work_schedule (employee_id, start_time, end_time) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, o.getEmployeeId());
            ps.setString(2, o.getStartTime());
            ps.setString(3, o.getEndTime());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(work_schedule o) throws SQLException {
        String sql = "UPDATE work_schedule SET employee_id = ?, start_time = ?, end_time = ? WHERE schedule_id = ?";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setInt(1, o.getEmployeeId());
            ps.setString(2, o.getStartTime());
            ps.setString(3, o.getEndTime());
            ps.setInt(4, o.getScheduleId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM work_schedule WHERE schedule_id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

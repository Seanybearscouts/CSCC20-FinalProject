package services.group3;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AttendanceDAO {
    public boolean addAttendance(AttendanceRecord record) {
        String sql = "INSERT INTO attendance "
                   + "(employee_number, work_date, time_in, time_out) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, record.getEmployeeNumber());
            stmt.setString(2, record.getWorkDate());
            stmt.setString(3, record.getTimeIn());
            stmt.setString(4, record.getTimeOut());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Could not add attendance: " + e.getMessage());
            return false;
        }
    }
    public boolean updateAttendance(AttendanceRecord record) {
        String sql = "UPDATE attendance SET time_in = ?, time_out = ? "
                   + "WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, record.getTimeIn());
            stmt.setString(2, record.getTimeOut());
            stmt.setInt(3, record.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Could not update attendance: " + e.getMessage());
            return false;
        }
    }
    public AttendanceRecord getByEmployeeAndDate(String employeeNumber,
                                                  String workDate) {
        String sql = "SELECT * FROM attendance "
                   + "WHERE employee_number = ? AND work_date = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, employeeNumber);
            stmt.setString(2, workDate);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new AttendanceRecord(
                        rs.getInt("id"),
                        rs.getString("employee_number"),
                        rs.getString("work_date"),
                        rs.getString("time_in"),
                        rs.getString("time_out")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not find attendance: " + e.getMessage());
        }

        return null;
    }
    public ArrayList<AttendanceRecord> getByEmployee(String employeeNumber) {
        ArrayList<AttendanceRecord> records = new ArrayList<AttendanceRecord>();
        String sql = "SELECT * FROM attendance WHERE employee_number = ? "
                   + "ORDER BY work_date";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, employeeNumber);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    records.add(new AttendanceRecord(
                        rs.getInt("id"),
                        rs.getString("employee_number"),
                        rs.getString("work_date"),
                        rs.getString("time_in"),
                        rs.getString("time_out")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not get employee attendance: " + e.getMessage());
        }

        return records;
    }
    public ArrayList<AttendanceRecord> getByDate(String workDate) {
        ArrayList<AttendanceRecord> records = new ArrayList<AttendanceRecord>();
        String sql = "SELECT * FROM attendance WHERE work_date = ? "
                   + "ORDER BY employee_number";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, workDate);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    records.add(new AttendanceRecord(
                        rs.getInt("id"),
                        rs.getString("employee_number"),
                        rs.getString("work_date"),
                        rs.getString("time_in"),
                        rs.getString("time_out")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not get date attendance: " + e.getMessage());
        }

        return records;
    }
}

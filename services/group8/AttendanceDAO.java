package services.group8;

import database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

/** All the SQL for the attendance table. This module only reads from it. */
public class AttendanceDAO {

    /** Records from the start date to the end date, inclusive. */
    public ArrayList<AttendanceRecord> getBetween(LocalDate start, LocalDate end) throws SQLException {
        String sql = "SELECT * FROM attendance WHERE work_date BETWEEN ? AND ?";
        ArrayList<AttendanceRecord> records = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, start.toString());
            stmt.setString(2, end.toString());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    records.add(new AttendanceRecord(
                            rs.getString("employee_number"),
                            LocalDate.parse(rs.getString("work_date")),
                            toTime(rs.getString("time_in")),
                            toTime(rs.getString("time_out"))));
                }
            }
        }
        return records;
    }

    /** The oldest date that has a record, or null if the table is empty. */
    public LocalDate getFirstDate() throws SQLException {
        String sql = "SELECT MIN(work_date) FROM attendance";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            if (rs.next() && rs.getString(1) != null) {
                return LocalDate.parse(rs.getString(1));
            }
        }
        return null;
    }

    private LocalTime toTime(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        return LocalTime.parse(text);
    }
}

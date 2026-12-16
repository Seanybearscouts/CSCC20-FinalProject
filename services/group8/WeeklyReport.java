package services.group8;

import dao.PersonnelDAO;
import models.Personnel;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

/** Monday to Friday marks of every active employee. */
public class WeeklyReport extends Report {

    private LocalDate monday;
    private PersonnelDAO personnelDAO = new PersonnelDAO();
    private AttendanceDAO attendanceDAO = new AttendanceDAO();

    public WeeklyReport(LocalDate monday) {
        this.monday = monday;
    }

    @Override
    public String getTitle() {
        return "Week of " + monday + " to " + monday.plusDays(4);
    }

    @Override
    public String[] getColumns() {
        return new String[] {"No.", "Name", "Mon", "Tue", "Wed", "Thu", "Fri"};
    }

    @Override
    public String[][] getRows() throws SQLException {
        ArrayList<AttendanceRecord> records = attendanceDAO.getBetween(monday, monday.plusDays(4));
        ArrayList<String[]> rows = new ArrayList<>();

        for (Personnel person : personnelDAO.getAll()) {
            if (!person.getIsActive()) {
                continue;
            }

            String[] row = new String[7];
            row[0] = person.getEmployeeNumber();
            row[1] = person.getFullName();

            for (int i = 0; i < 5; i++) {
                row[2 + i] = markFor(person, monday.plusDays(i), records);
            }
            rows.add(row);
        }
        return rows.toArray(new String[0][]);
    }

    private String markFor(Personnel person, LocalDate day, ArrayList<AttendanceRecord> records) {
        for (AttendanceRecord record : records) {
            if (record.getEmployeeNumber().equals(person.getEmployeeNumber())
                    && record.getWorkDate().equals(day)) {
                return record.getMark();
            }
        }

        // Absent only for a finished day on or after the hire date
        if (day.isBefore(LocalDate.now()) && !day.isBefore(person.getHireDate())) {
            return "A";
        }
        return "-";
    }
}

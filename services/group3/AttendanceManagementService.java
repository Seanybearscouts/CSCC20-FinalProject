package services.group3;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class AttendanceManagementService {
    private AttendanceDAO attendanceDAO;

    public AttendanceManagementService() {
        attendanceDAO = new AttendanceDAO();
    }
    public boolean timeIn(String employeeNumber, String time) {
        String today = LocalDate.now().toString();

        if (employeeNumber == null || employeeNumber.trim().isEmpty()) {
            return false;
        }

        if (!isValidTime(time)) {
            return false;
        }

        AttendanceRecord record =
            attendanceDAO.getByEmployeeAndDate(employeeNumber, today);

        if (record == null) {
            record = new AttendanceRecord(0, employeeNumber, today, time, null);
            return attendanceDAO.addAttendance(record);
        }
        if (record.getTimeIn() != null) {
            return false;
        }

        record.setTimeIn(time);
        return attendanceDAO.updateAttendance(record);
    }
    public boolean timeOut(String employeeNumber, String time) {
        String today = LocalDate.now().toString();

        if (!isValidTime(time)) {
            return false;
        }

        AttendanceRecord record =
            attendanceDAO.getByEmployeeAndDate(employeeNumber, today);

        if (record == null || record.getTimeIn() == null) {
            return false;
        }

        if (record.getTimeOut() != null) {
            return false;
        }

        if (LocalTime.parse(time).isBefore(LocalTime.parse(record.getTimeIn()))) {
            return false;
        }

        record.setTimeOut(time);
        return attendanceDAO.updateAttendance(record);
    }
    public boolean editAttendance(AttendanceRecord record) {
        if (record == null || record.getEmployeeNumber() == null
                || record.getWorkDate() == null) {
            return false;
        }

        if (record.getTimeIn() != null && !isValidTime(record.getTimeIn())) {
            return false;
        }

        if (record.getTimeOut() != null && !isValidTime(record.getTimeOut())) {
            return false;
        }

        if (record.getTimeIn() != null && record.getTimeOut() != null) {
            LocalTime in = LocalTime.parse(record.getTimeIn());
            LocalTime out = LocalTime.parse(record.getTimeOut());

            if (out.isBefore(in)) {
                return false;
            }
        }

        return attendanceDAO.updateAttendance(record);
    }

    public ArrayList<AttendanceRecord> findByEmployee(String employeeNumber) {
        return attendanceDAO.getByEmployee(employeeNumber);
    }

    public ArrayList<AttendanceRecord> findByDate(String workDate) {
        if (!isValidDate(workDate)) {
            return new ArrayList<AttendanceRecord>();
        }

        return attendanceDAO.getByDate(workDate);
    }

    private boolean isValidTime(String time) {
        try {
            LocalTime.parse(time);
            return true;
        } catch (DateTimeParseException | NullPointerException e) {
            return false;
        }
    }

    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (DateTimeParseException | NullPointerException e) {
            return false;
        }
    }
}

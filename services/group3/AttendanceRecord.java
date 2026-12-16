package services.group3;

import java.time.LocalDate;
import java.time.LocalTime;

/** One row of the attendance table, and the rules for marking it. */
public class AttendanceRecord {

    private static final LocalTime START = LocalTime.of(8, 0);
    private static final LocalTime END = LocalTime.of(17, 0);

    private String employeeNumber;
    private LocalDate workDate;
    private LocalTime timeIn;   // null if not recorded
    private LocalTime timeOut;  // null if not yet timed out

    public AttendanceRecord(String employeeNumber, LocalDate workDate, LocalTime timeIn, LocalTime timeOut) {
        this.employeeNumber = employeeNumber;
        this.workDate = workDate;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    /** P, L, UT, L/UT, or A when there is no time in. */
    public String getMark() {
        if (timeIn == null) {
            return "A";
        }

        boolean late = timeIn.isAfter(START);
        boolean undertime = timeOut != null && timeOut.isBefore(END);

        if (late && undertime) {
            return "L/UT";
        } else if (late) {
            return "L";
        } else if (undertime) {
            return "UT";
        }
        return "P";
    }
}

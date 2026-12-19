package services.group3;

public class AttendanceRecord {
    private int id;
    private String employeeNumber;
    private String workDate;
    private String timeIn;
    private String timeOut;

    public AttendanceRecord(int id, String employeeNumber, String workDate,
                            String timeIn, String timeOut) {
        this.id = id;
        this.employeeNumber = employeeNumber;
        this.workDate = workDate;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
    }

    public int getId() {
        return id;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public String getWorkDate() {
        return workDate;
    }

    public String getTimeIn() {
        return timeIn;
    }

    public String getTimeOut() {
        return timeOut;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTimeIn(String timeIn) {
        this.timeIn = timeIn;
    }

    public void setTimeOut(String timeOut) {
        this.timeOut = timeOut;
    }
}

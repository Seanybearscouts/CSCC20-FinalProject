# Group 3 - Attendance Management Service

CSCC 20 (Object Oriented Programming) Final Project

## Files
- `AttendanceRecord.java` - model class (id, employee number, work date, time in, time out)
- `AttendanceDAO.java` - database access (add, update, get by employee / date) using `database.DatabaseConnection`
- `AttendanceManagementService.java` - service logic (time in, time out, validation, records lookup)

## How to run
1. Clone the repository and open it in your IDE.
2. Make sure the shared database from the class Google Drive is set up and `DatabaseConnection` points to it.
3. Keep these files in the `services.group3` package (folder: `Service/group3`).
4. Call `AttendanceManagementService` from the main application.

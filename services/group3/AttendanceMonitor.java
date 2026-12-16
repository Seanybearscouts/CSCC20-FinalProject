package services.group3;

import database.DatabaseConnection;
import database.DatabaseInitializer;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

/** Entry point: handles the dialogs only. */
public class AttendanceMonitor {

    private static final String TITLE = "Attendance Monitoring";

    public static void main(String[] args) {
        // SQLite would silently create an empty database if run from the wrong folder
        if (!new File("database/hris.db").exists()) {
            showMessage("database/hris.db not found. Run this from the repo's main folder.");
            return;
        }

        try {
            try (Connection conn = DatabaseConnection.getConnection()) {
                DatabaseInitializer.initialize(conn); // adds the attendance table if missing
            }
            runMenu();
        } catch (SQLException e) {
            showMessage("Database error: " + e.getMessage());
        }
    }

    private static void runMenu() throws SQLException {
        AttendanceDAO dao = new AttendanceDAO();
        ArrayList<YearMonth> months = listMonths(dao.getFirstDate());

        DateTimeFormatter format = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
        String[] monthLabels = new String[months.size()];
        for (int i = 0; i < months.size(); i++) {
            monthLabels[i] = months.get(i).format(format);
        }

        while (true) {
            int m = choose("Select a month:", monthLabels);
            if (m == -1) {
                return; // Cancel closes the program
            }

            ArrayList<LocalDate> mondays = listMondays(months.get(m));
            String[] weekLabels = new String[mondays.size()];
            for (int i = 0; i < mondays.size(); i++) {
                LocalDate monday = mondays.get(i);
                boolean empty = dao.getBetween(monday, monday.plusDays(4)).isEmpty();
                weekLabels[i] = monday + " to " + monday.plusDays(4)
                        + (empty ? "  (no data)" : "  (has data)");
            }

            int w = choose("Select a week:", weekLabels);
            if (w == -1) {
                continue; // Cancel goes back to the months
            }

            LocalDate monday = mondays.get(w);
            if (dao.getBetween(monday, monday.plusDays(4)).isEmpty()) {
                showMessage("No data for this week.");
            } else {
                showReport(new WeeklyReport(monday));
            }
        }
    }

    /** Every month from the first record up to the current month. */
    private static ArrayList<YearMonth> listMonths(LocalDate firstDate) {
        YearMonth now = YearMonth.now();
        YearMonth month = (firstDate == null) ? now : YearMonth.from(firstDate);

        ArrayList<YearMonth> months = new ArrayList<>();
        months.add(month);
        while (month.isBefore(now)) {
            month = month.plusMonths(1);
            months.add(month);
        }
        return months;
    }

    /** Every Monday that falls inside the month. */
    private static ArrayList<LocalDate> listMondays(YearMonth month) {
        LocalDate day = month.atDay(1).with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));

        ArrayList<LocalDate> mondays = new ArrayList<>();
        while (YearMonth.from(day).equals(month)) {
            mondays.add(day);
            day = day.plusWeeks(1);
        }
        return mondays;
    }

    /** Shows a drop-down and returns the position picked, or -1 for Cancel. */
    private static int choose(String message, String[] options) {
        Object picked = JOptionPane.showInputDialog(null, message, TITLE,
                JOptionPane.QUESTION_MESSAGE, null, options, options[options.length - 1]);

        for (int i = 0; i < options.length; i++) {
            if (options[i].equals(picked)) {
                return i;
            }
        }
        return -1;
    }

    private static void showReport(Report report) throws SQLException {
        JTable table = new JTable(report.getRows(), report.getColumns());
        table.setDefaultEditor(Object.class, null); // read-only
        table.setDefaultRenderer(Object.class, new MarkRenderer());
        table.setRowHeight(26);
        table.getColumnModel().getColumn(0).setPreferredWidth(110);
        table.getColumnModel().getColumn(1).setPreferredWidth(220);

        JScrollPane pane = new JScrollPane(table);
        pane.setPreferredSize(new Dimension(760, 340));

        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.add(new JLabel("P = Present    L = Late    UT = Undertime    A = Absent    - = Not yet"),
                BorderLayout.NORTH);
        panel.add(pane, BorderLayout.CENTER);

        JOptionPane.showMessageDialog(null, panel, report.getTitle(), JOptionPane.PLAIN_MESSAGE);
    }

    private static void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message, TITLE, JOptionPane.INFORMATION_MESSAGE);
    }
}

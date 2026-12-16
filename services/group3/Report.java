package services.group3;

import java.sql.SQLException;

/** Anything that can be shown as a titled table. */
public abstract class Report {

    public abstract String getTitle();

    public abstract String[] getColumns();

    public abstract String[][] getRows() throws SQLException;
}

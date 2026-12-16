package services.group3;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/** Colors each cell of the table based on its mark. */
public class MarkRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        super.getTableCellRendererComponent(table, value, false, false, row, column);

        String text = value.toString();
        Color color = Color.WHITE;
        if (column >= 2) {
            if (text.equals("P")) {
                color = new Color(198, 239, 206); // green
            } else if (text.equals("A")) {
                color = new Color(255, 199, 206); // red
            } else if (!text.equals("-")) {
                color = new Color(255, 235, 156); // yellow: L, UT, L/UT
            }
        }

        setBackground(color);
        setForeground(Color.BLACK);
        setHorizontalAlignment(column == 1 ? LEFT : CENTER);
        return this;
    }
}

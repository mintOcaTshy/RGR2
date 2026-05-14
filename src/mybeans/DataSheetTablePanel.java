package mybeans;

import javax.swing.*;
import java.awt.*;

public class DataSheetTablePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable table;
    private DataTableModel tableModel;

    public DataSheetTablePanel() {
        this.tableModel = new DataTableModel(new DataSheet());
        this.table = new JTable(tableModel);
        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void setDataSheet(DataSheet dataSheet) {
        this.tableModel.setDataSheet(dataSheet);
    }

    public JTable getTable() { return table; }
}
package mybeans;

import javax.swing.table.AbstractTableModel;


public class DataTableModel extends AbstractTableModel {
    private static final long serialVersionUID = 1L;
    private DataSheet dataSheet;

    private final String[] columnNames = {"Ім'я дитини", "Рік народження", "Кількість"};

    public DataTableModel(DataSheet dataSheet) { this.dataSheet = dataSheet; }

    public void setDataSheet(DataSheet dataSheet) {
        this.dataSheet = dataSheet;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() { return dataSheet == null ? 0 : dataSheet.size(); }

    @Override
    public int getColumnCount() { return columnNames.length; }

    @Override
    public String getColumnName(int column) { return columnNames[column]; }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) { return true; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Data data = dataSheet.getDataItem(rowIndex);
        if (data == null) return null;
        switch (columnIndex) {
            case 0: return data.getDate();
            case 1: return data.getX();
            case 2: return data.getY();
            default: return null;
        }
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Data data = dataSheet.getDataItem(rowIndex);
        if (data == null || aValue == null) return;
        try {
            switch (columnIndex) {
                case 0: data.setDate(aValue.toString()); break;
                case 1: data.setX(Double.parseDouble(aValue.toString())); break;
                case 2: data.setY(Double.parseDouble(aValue.toString())); break;
            }
            fireTableCellUpdated(rowIndex, columnIndex);
        } catch (NumberFormatException ignored) {
        }
    }
}
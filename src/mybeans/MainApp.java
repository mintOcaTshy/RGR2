package mybeans;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;

public class MainApp extends JFrame {
    private DataSheet dataSheet = new DataSheet();
    private DataSheetTablePanel tablePanel = new DataSheetTablePanel();
    private DataSheetGraphPanel graphPanel = new DataSheetGraphPanel();

    public MainApp() {
        setTitle("Аналіз даних (JavaBeans)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 500);
        setLocationRelativeTo(null);

        tablePanel.setDataSheet(dataSheet);
        graphPanel.setDataSheet(dataSheet);

        setLayout(new BorderLayout());
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tablePanel, graphPanel);
        split.setDividerLocation(400);
        add(split, BorderLayout.CENTER);

        JPanel bp = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton add = new JButton("Add (+)");
        JButton del = new JButton("Del (-)");
        JButton open = new JButton("Відкрити");
        JButton save = new JButton("Зберегти");
        JButton clear = new JButton("Очистити");
        JButton exit = new JButton("Завершити");

        bp.add(add); bp.add(del); bp.add(open); bp.add(save); bp.add(clear); bp.add(exit);
        add(bp, BorderLayout.SOUTH);

        add.addActionListener(e -> { dataSheet.addDataItem(new Data("Нове ім'я", 2021, 0)); update(); });

        del.addActionListener(e -> {
            int r = tablePanel.getTable().getSelectedRow();
            if (r >= 0) {
                dataSheet.removeDataItem(r);
                update();
            }
        });

        clear.addActionListener(e -> { dataSheet = new DataSheet(); update(); });
        exit.addActionListener(e -> System.exit(0));

        open.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileFilter(new FileNameExtensionFilter("Data Files (*.xml, *.csv)", "xml", "csv"));
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    File f = fc.getSelectedFile();
                    dataSheet = f.getName().toLowerCase().endsWith(".csv") ? CSVProcessor.loadFromCSV(f) : XMLProcessor.loadFromXML(f);
                    update();
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Помилка читання файлу!"); }
            }
        });

        save.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileFilter(new FileNameExtensionFilter("XML Files (*.xml)", "xml"));
            fc.addChoosableFileFilter(new FileNameExtensionFilter("CSV Files (*.csv)", "csv"));
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    File f = fc.getSelectedFile();
                    String n = f.getName().toLowerCase();
                    if (fc.getFileFilter().getDescription().contains("CSV") || n.endsWith(".csv")) {
                        if (!n.endsWith(".csv")) f = new File(f.getAbsolutePath() + ".csv");
                        CSVProcessor.saveToCSV(dataSheet, f);
                    } else {
                        if (!n.endsWith(".xml")) f = new File(f.getAbsolutePath() + ".xml");
                        XMLProcessor.saveToXML(dataSheet, f);
                    }
                    JOptionPane.showMessageDialog(this, "Збережено!");
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Помилка збереження!"); }
            }
        });
    }

    private void update() {
        tablePanel.setDataSheet(dataSheet);
        graphPanel.setDataSheet(dataSheet);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}
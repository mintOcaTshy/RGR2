package mybeans;

import javax.swing.*;
import java.awt.*;

public class DataSheetGraphPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private DataSheet dataSheet;

    public DataSheetGraphPanel() {
        this.dataSheet = new DataSheet();
        setBackground(Color.WHITE);
    }

    public void setDataSheet(DataSheet dataSheet) {
        this.dataSheet = dataSheet;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth(), h = getHeight();
        if (w == 0 || h == 0) return;

        g2d.setColor(new Color(50, 50, 150));
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        String title = "Аналіз популярності дитячих імен";
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(title, (w - fm.stringWidth(title)) / 2, 30);

        double minX = Double.MAX_VALUE, maxX = -Double.MAX_VALUE;
        double minY = 0, maxY = -Double.MAX_VALUE;

        if (dataSheet != null && dataSheet.size() > 0) {
            for (int i = 0; i < dataSheet.size(); i++) {
                Data d = dataSheet.getDataItem(i);
                if (d == null) continue;
                if (d.getX() < minX) minX = d.getX();
                if (d.getX() > maxX) maxX = d.getX();
                if (d.getY() > maxY) maxY = d.getY();
            }
        }

        if (minX == Double.MAX_VALUE) return;
        if (maxX == minX) { minX -= 1; maxX += 1; }
        if (maxY == minY) { maxY += 1; }

        int padding = 50;
        int paddingTop = 60;

        double scaleX = (w - 2.0 * padding) / (maxX - minX);
        double scaleY = (h - padding - paddingTop) / (maxY - minY);

        g2d.setColor(Color.BLACK);
        g2d.drawLine(padding, h - padding, w - padding, h - padding);
        g2d.drawLine(padding, paddingTop, padding, h - padding);

        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString(String.valueOf((int)minX) + " рік", padding, h - padding + 20);
        g2d.drawString(String.valueOf((int)maxX) + " рік", w - padding - 40, h - padding + 20);
        g2d.drawString("Кількість", 5, paddingTop - 10);
        g2d.drawString(String.valueOf((int)maxY), 5, paddingTop + 15);

        if (dataSheet != null) {
            double threshold = maxY * 0.85;

            for (int i = 0; i < dataSheet.size(); i++) {
                Data d = dataSheet.getDataItem(i);
                if (d == null) continue;

                int px = padding + (int) ((d.getX() - minX) * scaleX);
                int py = h - padding - (int) ((d.getY() - minY) * scaleY);

                g2d.setColor(new Color(0, 120, 255, 60));
                g2d.fillOval(px - 3, py - 3, 6, 6);

                if (d.getY() >= threshold) {
                    g2d.setColor(Color.RED);
                    g2d.setFont(new Font("Arial", Font.BOLD, 14));
                    g2d.drawString(d.getDate(), px + 6, py + 4);
                }
            }
        }
    }
}
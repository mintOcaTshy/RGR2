package mybeans;

import java.io.*;


public class CSVProcessor {


    public static void saveToCSV(DataSheet ds, File file) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("Name,Year,Count\n");
            for (int i = 0; i < ds.size(); i++) {
                Data d = ds.getDataItem(i);
                if (d != null) {
                    bw.write(d.getDate() + "," + d.getX() + "," + d.getY() + "\n");
                }
            }
        }
    }

    public static DataSheet loadFromCSV(File file) throws Exception {
        DataSheet ds = new DataSheet();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains("year") || line.toLowerCase().contains("date")) {
                    continue;
                }

                String[] p = line.split(",");

                if (p.length >= 6) {
                    try {
                        String name = p[3].trim();
                        double year = Double.parseDouble(p[0].trim());
                        double count = Double.parseDouble(p[4].trim());
                        ds.addDataItem(new Data(name, year, count));
                    } catch (NumberFormatException ignored) {
                    }
                }
                else if (p.length >= 3) {
                    try {
                        ds.addDataItem(new Data(
                                p[0].trim(),
                                Double.parseDouble(p[1].trim()),
                                Double.parseDouble(p[2].trim())
                        ));
                    } catch (NumberFormatException ignored) {}
                }
            }
        }
        return ds;
    }
}
package mybeans;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class XMLProcessor {
    public static void saveToXML(DataSheet dataSheet, File file) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        Element root = doc.createElement("DataSheet");
        doc.appendChild(root);
        for (int i = 0; i < dataSheet.size(); i++) {
            Data d = dataSheet.getDataItem(i);
            if (d == null) continue;
            Element el = doc.createElement("Data");
            el.setAttribute("date", d.getDate() != null ? d.getDate() : "");
            el.setAttribute("x", String.valueOf(d.getX()));
            el.setAttribute("y", String.valueOf(d.getY()));
            root.appendChild(el);
        }
        Transformer tr = TransformerFactory.newInstance().newTransformer();
        tr.setOutputProperty(OutputKeys.INDENT, "yes");
        tr.transform(new DOMSource(doc), new StreamResult(file));
    }

    public static DataSheet loadFromXML(File file) throws Exception {
        DataSheet ds = new DataSheet();
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file);
        NodeList nl = doc.getElementsByTagName("Data");
        for (int i = 0; i < nl.getLength(); i++) {
            Element e = (Element) nl.item(i);
            ds.addDataItem(new Data(e.getAttribute("date"), Double.parseDouble(e.getAttribute("x")), Double.parseDouble(e.getAttribute("y"))));
        }
        return ds;
    }
}
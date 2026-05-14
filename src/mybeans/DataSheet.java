package mybeans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DataSheet implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Data> dataCollection = new ArrayList<>();

    public void addDataItem(Data data) { this.dataCollection.add(data); }

    public void removeDataItem(int index) {
        if (index >= 0 && index < dataCollection.size()) {
            this.dataCollection.remove(index);
        }
    }

    public Data getDataItem(int index) {
        if (index >= 0 && index < dataCollection.size()) return dataCollection.get(index);
        return null;
    }

    public int size() { return dataCollection.size(); }
}
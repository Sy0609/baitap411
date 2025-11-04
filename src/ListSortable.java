import java.util.ArrayList;
import java.util.Collections;

public class ListSortable {
    ArrayList<KLTN> list = new ArrayList<>();

    public void add(KLTN k) {
        list.add(k);
    }

    public void sort() {
        Collections.sort(list);
    }

    public void print() {
        for (KLTN k : list) {
            System.out.println(k);
        }
    }
}

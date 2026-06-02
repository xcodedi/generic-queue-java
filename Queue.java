import java.util.ArrayList;

public class Queue<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void add(T obj) {
        items.add(obj);
    }

    public T next() {
        if (isEmpty()) {
            return null;
        }
        return items.remove(0);
    }

    public T first() {
        if (isEmpty()) {
            return null;
        }
        return items.get(0);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    public void list() {
        for (T item : items) {
            System.out.println(item);
        }
    }
}
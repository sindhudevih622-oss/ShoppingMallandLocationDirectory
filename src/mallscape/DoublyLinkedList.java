package mallscape;

import java.util.LinkedList;
import java.util.List;

public class DoublyLinkedList<T> {

    private LinkedList<T> items = new LinkedList<>();

    public void add(T item) {
        items.add(item);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public T get(int index) {
        return items.get(index);
    }

    public List<T> toList() {
        return new LinkedList<>(items);
    }
}